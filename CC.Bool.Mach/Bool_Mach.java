package CC.Bool;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif;
import java.util.Collection;
import java.util.Iterator;

public interface Bool_Mach
{
//	Clas_Rap Class=Stat_Notif.Init_StRt_Nd(Bool_Mach.class,
//		Clas_Rap.class
//	);/*Dep done*/

	boolean Eql(boolean A,boolean B);
		default boolean Or(Iterable<Boolean> List,boolean Sek)
		{
			for(boolean Item:List){if(Eql(Sek,Item)){return true;}}
			return false;
		}
		default boolean Al(Iterable<Boolean> List,boolean Sek)
		{
			for(boolean Item:List){if(!Eql(Sek,Item)){return false;}}
			return true;
		}
		default boolean Xr(Iterable<Boolean> List,boolean Sek,int Num)
		{
			int Indx=0,Count=0;
			Iterator<Boolean> Itr=List.iterator();
			for(;Itr.hasNext()&&Count<Num;Count+=1)
			{
				if(Eql(Sek,Itr.next())){return false;}
			}
			for(;Itr.hasNext();Indx+=1){}
			return true;
		}
		default boolean Ad_Absnt(Collection<Boolean> List,boolean Item)
		{
			if(!Al(List,Item))
			{
				List.add(Item);

				return true;
			}
			return false;
		}

	default void Ad_Absnt(Collection<Boolean> To,Boolean... From){for(boolean Item:From){Ad_Absnt(To,Item);}}
	default void Ad_Absnt(Collection<Boolean> To,boolean... From){for(boolean Item:From){Ad_Absnt(To,Item);}}
	default void Ad_Absnt(Collection<Boolean> To,Iterable<Boolean> From){for(boolean Item:From){Ad_Absnt(To,Item);}}
	default void Uniq_List(Collection<Boolean> To,Boolean... From){Ad_Absnt(To,From);}
	default void Uniq_List(Collection<Boolean> To,boolean... From){Ad_Absnt(To,From);}
	default void Uniq_List(Collection<Boolean> To,Iterable<Boolean> From){Ad_Absnt(To,From);}
		default void Uniq_List(Collection<Boolean> To,Boolean[]... From_List){for(Boolean[] From:From_List){Uniq_List(To,From);}}
		default void Uniq_List(Collection<Boolean> To,boolean[]... From_List){for(boolean[] From:From_List){Uniq_List(To,From);}}
		default void Uniq_List(Collection<Boolean> To,Iterable<Boolean>... From_List){for(Iterable<Boolean> From:From_List){Uniq_List(To,From);}}
	default int Uniq_Num(Collection<Boolean> To,Iterable<Boolean> From)
	{
		Uniq_List(To,From);

		return To.size();
	}
	default int Uniq_Num(Collection<Boolean> To,Boolean... From)
	{
		Uniq_List(To,From);

		return To.size();
	}
	default int Uniq_Num(Collection<Boolean> To,Iterable<Boolean>... From_List)
	{
		Uniq_List(To,From_List);

		return To.size();
	}
	default int Uniq_Num(Collection<Boolean> To,boolean[]... From)
	{
		Uniq_List(To,From);

		return To.size();
	}
}