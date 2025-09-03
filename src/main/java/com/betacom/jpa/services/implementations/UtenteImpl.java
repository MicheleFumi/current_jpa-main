package com.betacom.jpa.services.implementations;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.UtenteDTO;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.models.Utente;
import com.betacom.jpa.repositories.IUtenteRepository;
import com.betacom.jpa.requests.UtenteReq;
import com.betacom.jpa.services.interfaces.IUtenteServices;
import com.betacom.jpa.utils.Roles;
import com.betacom.jpa.utils.Utilities;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class UtenteImpl extends Utilities  implements IUtenteServices {
	
	private IUtenteRepository utenR;
	

	public UtenteImpl(IUtenteRepository utenR) {
		super();
		this.utenR = utenR;
	}

	@Override
	public void create(UtenteReq req) throws Exception {
		Optional<Utente> u = utenR.findByUserName(req.getUserName().trim());
		if(u.isPresent()) {
			throw new AcademyException("Username Esistente");
		}
		
		Utente ut = new Utente();
		ut.setUserName(req.getUserName());
		ut.setPwd(req.getPwd());
		ut.setEmail(req.getEmail());
		ut.setRole(Roles.valueOf(req.getRole()));
		utenR.save(ut);
	}

	@Override
	public void update(UtenteReq req) throws Exception {
		Optional<Utente> u = utenR.findById(req.getId());
		if(u.isEmpty())
			throw new AcademyException("Username Esistente");
		if(req.getUserName()!=null)
			u.get().setUserName(req.getUserName());
		if(req.getPwd()!=null)
			u.get().setPwd(req.getPwd());
		if(req.getRole()!=null)
			u.get().setRole(Roles.valueOf(req.getRole()));
		if(req.getEmail()!=null)
			u.get().setEmail(req.getEmail());
			
		utenR.save(u.get());
	}

	@Override
	public UtenteDTO remove(UtenteReq req) throws Exception {
		Optional<Utente> u = utenR.findById(req.getId());
		if(u.isEmpty())
			throw new AcademyException("Username Esistente");
		utenR.delete(u.get());
		return UtenteDTO.builder()
						.id(u.get().getId())
						.userName(u.get().getUserName())
						.pwd(u.get().getPwd())
						.email(u.get().getEmail())
						.role(u.get().getRole().toString())
						.build();
		
	}

	@Override
	public List<UtenteDTO> listAll() {
		List<Utente> lU = utenR.findAll();
		return lU.stream()
				.map(u->UtenteDTO.builder()
						.id(u.getId())
						.userName(u.getUserName())
						.pwd(u.getPwd())
						.email(u.getEmail())
						.role(u.getRole().toString())
						.build()
						).collect(Collectors.toList());
		
	}

	@Override
	public UtenteDTO findById(Integer id) throws Exception {
		Optional<Utente> u = utenR.findById(id);
		if(u.isEmpty())
			throw new AcademyException("Username Esistente");
		Utente ut = u.get();
		
		return UtenteDTO.builder()
				.id(ut.getId())
				.userName(ut.getUserName())
				.pwd(ut.getPwd())
				.email(ut.getEmail())
				.role(ut.getRole().toString())
				.build();
	}

}
