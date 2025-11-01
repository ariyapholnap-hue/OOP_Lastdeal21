
public class Special_card {
    private String name;


    public Special_card(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // ฟังก์ชันนี้จะทำงานเวลาถูกใช้
    public void activate(Player player, Player enemy, GameLogic logic) {
        switch (name) {
            case "FORCE DRAW":
                enemy.addCard(logic.getDeck().drawCard());
                System.out.println("💥 Enemy forced to draw!");
                break;

            case "GUARDIAN HEART":
                player.setGuarded(true);
                System.out.println("🛡️ Guardian Heart activated!");
                break;

            case "SWAP":
                logic.swapHands(player, enemy);
                System.out.println("🔁 Cards swapped!");
                break;

            case "DOUBLE":
                logic.setDoubleDamage(true);
                System.out.println("🔥 Damage doubled!");
                break;

            case "RETURN":
                player.clearHand();
                player.addCard(logic.getDeck().drawCard());
                player.addCard(logic.getDeck().drawCard());
                System.out.println("🔄 Cards returned!");
                break;

            default:
                System.out.println("Unknown special card.");
        }
    }
}