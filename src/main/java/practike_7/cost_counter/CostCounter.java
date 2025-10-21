package practike_7.cost_counter;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

public class CostCounter {
    //массив, индекс = номер месяца
    private ArrayList<Double> costsPerMonth;
    //считать месяц с минимальным расходом

    public CostCounter(){
        this.costsPerMonth = new ArrayList<>();
    }

    //метод добавления значения по номеру месяца(от 1 до 12) и расходом в этот месяц
    public void addCosts(int month, Double costs){
        costsPerMonth.add(month-1, costs);
    }

    //месяц получение значения расхода по месяцу
    public Double getCosts(int month){
        return costsPerMonth.get(month-1);
    }

    //считать минимальным расход за месяц
    public Double MinCostPerMonth() {
        AtomicReference<Double> min = new AtomicReference<>(costsPerMonth.getFirst());
        costsPerMonth.forEach(
                costsPerMonth -> {
                    if (costsPerMonth < min.get()) {
                        min.set(costsPerMonth);
                    }
                }
        );
        return min.get();
    }
}
