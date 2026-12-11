package model;

public enum Position
{
    QB //Quarterback
    {
        @Override
        public String toString()
        {
            return "QB";
        }
    },
    RB //Running back
    {
        @Override
        public String toString()
        {
            return "RB";
        }
    },
    WR // Wide Receiver
    {
        @Override
        public String toString()
        {
            return "WR";
        }
    },
    TE // Tight End
    {
        @Override
        public String toString()
        {
            return "TE";
        }
        
    },
    K // Kicker
    {
        @Override
        public String toString()
        {
            return "K";
        }
    },
    DST // Defense/Special Team
    {
        @Override
        public String toString()
        {
            return "DST";
        }
    },
    IDP // Individual Defensive Player
    {
        @Override
        public String toString()
        {
            return "IDP";
        }
    },
    FLEX
    {
        @Override
        public String toString()
        {
            return "FLEX";
        }
    },
    UNKNOWN
    {
        @Override
        public String toString()
        {
            return "UNK";
        }
    }
}
