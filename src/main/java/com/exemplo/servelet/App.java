package com.exemplo.servelet;

import PatterFactory.IcmsFactory;
import PatterFactory.IcmsMG;
import modelo.Orcamento;

import java.math.BigDecimal;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main(String[] args) {

        Orcamento orcamento = new Orcamento("ICMS_MG", new BigDecimal("1000.00"));
        IcmsFactory icmsFactory = new IcmsFactory();
        BigDecimal resultado = icmsFactory.getIcmsPorEstado("ICMS_MG").calculoPorRegiao(orcamento);

        System.out.println(resultado);
    }
}
