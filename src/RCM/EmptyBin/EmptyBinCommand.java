package RCM.EmptyBin;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import RCM.Command;

class EmptyBinCommand implements Command
{
	EmptyBinCommand(){}
	public MachineBin execute(MachineBin bin) {
		bin.setUsedCapacityInWeight(0);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
		LocalDateTime now = LocalDateTime.now();  
		bin.setLastEmptyDateTime(dtf.format(now));
		return bin;
	}
	
	public boolean enable(boolean state)
	{
		return state;
	}


}
