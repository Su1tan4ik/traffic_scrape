package lab1;
public class NetflixSubscription {
    enum Plan{
        Basic(8),Standard(12),Premium(18);

        private final int price; // Цена, которая фиксирована для каждого плана

        Plan(int price){
            this.price = price;
        }
        public int getPrice(){
            return price;
        }

    }
    // Статическое  поле - отслеживает количество подписчиков, общее для всех объектов
    private static int totalSubscribers= 0;
    private final String subscriberName;
    private Plan subscriberPlan;
    private static final String service_name = "Netflix";
    // Блок инициализации (выполняется при создании объекта)
    {
        totalSubscribers++;
    }
    public NetflixSubscription(String subscriberName, Plan subscriberPlan){
        this.subscriberName = subscriberName;
        this.subscriberPlan = subscriberPlan;
    }
    public NetflixSubscription(String subscriberName) {
        this(subscriberName, Plan.Basic);
    }
    public void upgradePlan(Plan newplan){
        this.subscriberPlan = newplan;
    }
    public void printDetails(){
        System.out.println(this.subscriberName + " has plan " + this.subscriberPlan + " for $" + this.subscriberPlan.getPrice() + " for month ");

    }
    //принадлежит классу, не зависит от конкретного экземпляра
    public static void totalSubscribers(){
        System.out.println("Total Subscribers of : " + service_name + ": " + totalSubscribers);
    }
    public String getServiceName(){
        return service_name;
    }

    public String getSubscriberName() {
        return subscriberName;
    }
}
