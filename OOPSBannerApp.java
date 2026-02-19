class OOPSBannerApp 
{
    public static void main() 
    {
        String[] banner = {
            "*********   *********   *********  *********",
            "*       *   *       *   *       *  *        ",
            "*       *   *       *   *       *  *        ",
            "*       *   *       *   *********  *********",
            "*       *   *       *   *                  *",
            "*       *   *       *   *                  *",
            "*********   *********   *          *********"
        };

        for (int i = 0; i < banner.length; i++) 
        {
            System.out.println(banner[i]);
        }
    }
}