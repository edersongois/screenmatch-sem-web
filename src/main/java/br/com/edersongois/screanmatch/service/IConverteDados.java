package br.com.edersongois.screanmatch.service;

public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe);
}
