
public class Pokeball {
	    protected float bonusSuccessRate;

	    public Pokeball(float bonusSuccessRate) {
	        this.bonusSuccessRate = bonusSuccessRate;
	    }

	    public boolean throwBall(Pokemon pokemon) {
	        return Math.random() < bonusSuccessRate;
	    }
	}



