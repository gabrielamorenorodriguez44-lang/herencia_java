package com.example;

public class Transporte {

   private String idTransporte;
   private double combustible;
   private double capacidadCarga;

public Transporte(String idTransporte, double combustible, double capacidadCarga){
    this.capacidadCarga = capacidadCarga;
    this.combustible = combustible;
    this.idTransporte = idTransporte;


}

public void setCombustible(double nivel){
    if (nivel < 0){
        this.combustible = 0;
    }else if (nivel > 100){
        this.combustible = 100;
    }else{
        this.combustible = nivel;
    }
}



public void setCapacidadCarga(double carga){
    if(carga >= 0) {
        

        this.capacidadCarga = carga;
}else{
    System.out.println("Error: la capacidad de carga no puede ser negativa");
}
}



public String getIdTransporte(){
  return idTransporte;
}

public double getCapacidadCarga(){
  return capacidadCarga;
}

public double getCombustible(){
  return combustible;
}





public void viajar(int distancia){
    double  consumo = distancia / 10.0;
    if (combustible >= consumo){
        combustible -= consumo;
        System.out.print("viaje realizado. Combustible restante" + combustible);
    }else{
        System.out.println("No hay suficiente combustible ");
    }
}

}


