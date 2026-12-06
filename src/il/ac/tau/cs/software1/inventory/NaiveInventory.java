package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] mCollectibles = new Collectible[INITIAL_CAPACITY]; // an array of Collectibles
	private int mCount; // how many items are actually stored

	public NaiveInventory() {
		mCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		// If the array is full, create a new array with double the capacity
		if(mCount == mCollectibles.length) {
			Collectible[] newCollectibles = new Collectible[mCollectibles.length * 2];
			for (int i = 0; i < mCollectibles.length; i++) {
				newCollectibles[i] = mCollectibles[i];
			}
			mCollectibles = newCollectibles;
		}

		// Add the new collectible to the array and increment the count
		mCollectibles[mCount] = collectible;
		mCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < mCount; i++) {
			totalWeight += mCollectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return mCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return mCollectibles;
	}
}
