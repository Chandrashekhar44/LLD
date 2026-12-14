
package Tomato;

import java.util.List;

import Tomato.factories.NowOrderFactory;
import Tomato.factories.OrderFactory;
import Tomato.factories.ScheduledOrderFactory;
import Tomato.managers.OrderManager;
import Tomato.models.Cart;
import Tomato.models.MenuItem;
import Tomato.models.Order;
import Tomato.models.Restaurent;
import Tomato.models.User;
import Tomato.services.NotificationService;
import Tomato.strategies.PaymentStrategy;

public class TomatoOrchestrator {

    public void placeOrder(
            User user,
            Restaurent restaurent,
            List<MenuItem> selectedItems,
            String orderType,
            PaymentStrategy paymentStrategy,
            boolean isScheduled,
            String scheduleTime) {

        Cart cart = user.getCart();

        cart.setRestaurent(restaurent);

        for (MenuItem item : selectedItems) {
            cart.addItem(item);
        }

        double total = cart.getTotalCost();

        OrderFactory factory;

        if (isScheduled) {
            factory = new ScheduledOrderFactory(scheduleTime);
        } else {
            factory = new NowOrderFactory();
        }

        Order order = factory.createOrder(
            user,
            cart,
            restaurent,
            cart.getItems(),
            paymentStrategy,
            total,
            orderType
        );

        if (!order.processPayment()) {
            return;
        }

        OrderManager.getInstance().addOrder(order);

        NotificationService.notify(order);

        cart.clear();

        System.out.println("----------------------------------");
        System.out.println("Order placed successfully!");
        System.out.println("Scheduled: "
            + (isScheduled ? scheduleTime : "Immediate"));
        System.out.println("----------------------------------");
    }
}
