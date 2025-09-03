package com.betacom.jpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.betacom.jpa.dto.UtenteDTO;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.requests.UtenteReq;
import com.betacom.jpa.response.ResponseBase;
import com.betacom.jpa.response.ResponseList;
import com.betacom.jpa.response.ResponseObject;
import com.betacom.jpa.services.interfaces.IUtenteServices;

import lombok.extern.log4j.Log4j2;

@Log4j2
@RestController
@RequestMapping("/rest/utente")
public class UtenteController {
	
	private IUtenteServices utenteS;
	
	
	public UtenteController(IUtenteServices utenteS) {
	
		this.utenteS = utenteS;
	}


	@GetMapping("/list")
	public ResponseList<UtenteDTO> list() {
		ResponseList<UtenteDTO> r = new ResponseList<UtenteDTO>();
	
		
		
		try {
			r.setDati(utenteS.listAll());
			r.setRc(true);
		} catch (Exception e) {
			r.setRc(false);
			r.setMsg(e.getMessage());
		}
		return r;
	}
	
	@PostMapping("/create")

	public ResponseBase create(@RequestBody (required = true)  UtenteReq req) {
		ResponseBase r = new ResponseBase();
		try {
			utenteS.create(req);
			r.setRc(true);
		} catch (Exception e) {
			r.setRc(false);
			r.setMsg(e.getMessage());
		}
		return r;
	}
	
	@PostMapping("/delete")

	public ResponseBase delete(@RequestBody (required = true)  UtenteReq req) {
		ResponseBase r = new ResponseBase();
		try {
			UtenteDTO u = utenteS.remove(req);
			r.setRc(true);
			r.setMsg(u.getUserName());
			
		} catch (Exception e) {
			r.setRc(false);
			r.setMsg(e.getMessage());
		}
		return r;
	}
	
	@GetMapping("/findById")

	public ResponseObject<UtenteDTO> findById(@RequestParam (required = true)  Integer id) {
		ResponseObject<UtenteDTO> r = new ResponseObject<UtenteDTO>();
		try {
			
			r.setRc(true);
			r.setDati(utenteS.findById(id));
		} catch (Exception e) {
			r.setRc(false);
			r.setMsg(e.getMessage());
		}
		return r;
	}
	
	@PutMapping("/update")
	public ResponseBase update(@RequestBody (required = true) UtenteReq req) {
		log.debug("update :" + req);
		ResponseBase r = new ResponseBase();
		r.setRc(true);
		try {
			utenteS.update(req);
		} catch (Exception e) {
			r.setMsg(e.getMessage());
			r.setRc(false);
		}
		return r;
	}
}
