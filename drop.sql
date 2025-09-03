
    set client_min_messages = WARNING;

    alter table if exists abbonamento_attivita 
       drop constraint if exists FK853iwjge5sco7nac3v8pvs72v;

    alter table if exists abbonamento_attivita 
       drop constraint if exists FKfhhqg5c103w2g6jviiu8ga1lu;

    alter table if exists addbonamento_socio 
       drop constraint if exists FKef85pdqwixu4sn71s5skmio3e;

    alter table if exists certificato_medico 
       drop constraint if exists FKr17u6bpruq0epjt5g760mbe7c;

    drop table if exists abbonamento_attivita cascade;

    drop table if exists addbonamento_socio cascade;

    drop table if exists attivita cascade;

    drop table if exists certificato_medico cascade;

    drop table if exists messaggi_systema cascade;

    drop table if exists socio cascade;

    drop table if exists utente_jpa cascade;
