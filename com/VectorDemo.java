package Vector.com;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) 
	{
		IPLteam team = new IPLteam("SRH");
		team.addplayer(new Player(101, "Abhishek", 4500D));
		team.addplayer(new Player(102, "Head", 2700D));
		team.addplayer(new Player(103, "Ishan", 6700D));
		team.addplayer(new Player(104, "Nitish", 5800D));
		
		team.ShowlistofPlayer();
		
		team.removeorRetain();
		System.out.println("Final Player List :");
		team.ShowlistofPlayer();
		
		
	

	}

}

record Player(Integer id, String name,Double price)
{
	
}

class IPLteam
{
	String name;
	List<Player> listofPlayer;
	
	public IPLteam(String name) {
		super();
		this.name=name;
		listofPlayer = new Vector<>();
	}
	

	public void addplayer(Player player)
	{
		listofPlayer.add(player);
	}
	
	public void ShowlistofPlayer()
	{
		listofPlayer.forEach(IO::println);
	}
	
	public void removeorRetain()
	{
		Iterator<Player> iterator = listofPlayer.iterator();
		
		while(iterator.hasNext())
		{
			Player player = iterator.next();
			
			
			if(player.price() >=5000)
			{
				iterator.remove();
			}
		}
		
	}	
	
}

