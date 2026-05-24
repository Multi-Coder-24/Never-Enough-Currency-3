package org.multicoder.nec3.shop;

import java.util.Date;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class ShopTimer {
    public static class ShopTimerEvent extends TimerTask {
        @Override
        public void run() {
            Random rnd = new Random();
            INSTANCE.STOCK.get(0).CyclePrice(rnd);
            INSTANCE.STOCK.get(1).CyclePrice(rnd);
            INSTANCE.STOCK.get(2).CyclePrice(rnd);
            INSTANCE.STOCK.get(3).CyclePrice(rnd);
            INSTANCE.STOCK.get(4).CyclePrice(rnd);
            INSTANCE.STOCK.get(5).CyclePrice(rnd);
            INSTANCE.STOCK.get(6).CyclePrice(rnd);
            INSTANCE.STOCK.get(7).CyclePrice(rnd);
            INSTANCE.STOCK.get(8).CyclePrice(rnd);
            INSTANCE.STOCK.get(9).CyclePrice(rnd);
            INSTANCE.STOCK.get(10).CyclePrice(rnd);
            INSTANCE.STOCK.get(11).CyclePrice(rnd);
        }
    }
        public static Timer timer;
        public static void Scheduler(){
            timer = new Timer();
            timer.schedule(new ShopTimerEvent(), new Date(),3600000L);
        }
        public static void CancelSchedule(){
            timer.cancel();
        }
        public static NEC3ServerShop INSTANCE;

}
