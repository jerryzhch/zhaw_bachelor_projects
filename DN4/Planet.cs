using Dn4.Properties;
using System.Drawing;
using DN4;
using Image = System.Drawing.Image;

namespace Dn4
{
    internal class Planet : Orb
    {
        Image image;
        public Planet(string name, double x, double y, double vx, double vy, double m) : base(name, x, y, vx, vy, m)
        {
            if (name != null)
                image = (Bitmap)Resources.ResourceManager.GetObject(name);
        }
        public override void Draw(Graphics g)
        {
            g.DrawImage(image, (int)(pos[0] - (image.Width / 2) / 2), (int)(pos[1] - (image.Height / 2) / 2), (int)image.Width / 2, (int)image.Height / 2);
        }
    }
}