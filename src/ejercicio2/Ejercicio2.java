package ejercicio2;

		public class Ejercicio2 {

		    public static void main(String[] args) {


		        double valorEspecial = -999.0;

		       
		        double[] temperaturas = {
		            15.0, 18.0, 14.0, 22.0, -999.0,
		            10.0, 12.0, 9.0, 10.0, -999.0,
		            20.0, 25.0, 20.0
		        };

		        analizarClima(temperaturas, valorEspecial);
		    }

		    public static void analizarClima(double[] temperaturas,
		                                     double valorEspecial) {

		        int diaActual = 1;
		        int diaMasInestable = 0;

		       
		        double maxIncrementoGlobal = 0;

		        int i = 0;

		        
		        while (i < temperaturas.length) {

		      
		            if (temperaturas[i] == valorEspecial) {
		                i++;
		                continue;
		            }

		            
		            int inicioDia = i;

		          
		            while (i < temperaturas.length &&
		                   temperaturas[i] != valorEspecial) {

		                i++;
		            }

		            
		            int ultimoDatoDia = i - 1;

		            int descensos = 0;
		            double maxIncrementoDia = 0;


		            for (int k = inicioDia;
		                 k < ultimoDatoDia;
		                 k++) {

		                double diferencia =
		                        temperaturas[k + 1] -
		                        temperaturas[k];



		                if (diferencia > 0) {

		                    if (diferencia > maxIncrementoDia) {
		                        maxIncrementoDia = diferencia;
		                    }

		                }

		                else if (diferencia < 0) {

		                    descensos++;
		                }
		            }


		            boolean coincideExtremos =
		                    temperaturas[inicioDia] ==
		                    temperaturas[ultimoDatoDia];


		            if (maxIncrementoDia > maxIncrementoGlobal) {

		                maxIncrementoGlobal = maxIncrementoDia;
		                diaMasInestable = diaActual;
		            }


		            System.out.println("========= DÍA "
		                    + diaActual + " =========");

		            System.out.println("Descensos detectados: "
		                    + descensos);

		            System.out.println("Mayor incremento: "
		                    + maxIncrementoDia);

		            System.out.println(
		                    "¿Primer y último valor iguales?: "
		                    + (coincideExtremos ? "SÍ" : "NO"));

		            System.out.println();


		            diaActual++;


		            i++;
		        }


		        System.out.println(
		                "===== RESULTADO FINAL =====");

		        System.out.println(
		                "Día más inestable: Día "
		                + diaMasInestable);

		        System.out.println(
		                "Mayor incremento registrado: "
		                + maxIncrementoGlobal);
		    }
		
	}


