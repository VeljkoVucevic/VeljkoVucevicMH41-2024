package geometry;

public interface Moveable {

	//konstante se kucaju velikim slovima
	//u interfejsima se ne moze deklarisati public, private
	//mora biti public static final
	//umesto extends, kod intefejsa je implements
	//moze se implementirati vise interfejsa za jednu klasu
	//interfejsi predstavljaju neku ulogu
	//metode se ne mogu praviti u interfejsima, samo apstraktne mogu
	
	//interfejsi dozvoljavaju samo staticke konstante
	//public static final boolean VALID = true;
	
	//interfejsi mogu imati samo apstraktne meode
	//public abstract void primer();
	
	
	//S obzirom da se ocekuje da su metode javne i apstraktne, public i abstract kljucne reci se mogu izostaviti
	void moveTo(int x, int y); //public abstract smo imali ispred, ali ne moramo pisati
	
	void moveBy(int byX, int byY); //public abstract smo imali ispred, ali ne moramo pisati
	
	
}
