package RCM;

import RCM.EmptyBin.MachineBin;

public interface Command {
    public MachineBin execute(MachineBin bin);
}
