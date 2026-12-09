


using System;
using System.Windows.Forms;
using System.Xml;

/// <summary>
/// <author email="tellaval@students.zhaw.ch">Valentino Tella</author>
/// <author email="moenckar@students.zhaw.ch">Karin Mönch</author>
/// </summary>
namespace DN8
{
    public partial class Form1 : Form
    {
        private string endpoint = "https://intra.zhaw.ch/personensuche/";
        private bool onSearchPage = false;

        public Form1()
        {
            InitializeComponent();
            webBrowser1.Url = new Uri(endpoint);
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }

        private void webBrowser1_DocumentCompleted(object sender, WebBrowserDocumentCompletedEventArgs e)
        {
            onSearchPage = e.Url.ToString().StartsWith("https://intra.zhaw.ch/personensuche/");
        }

        private void searchBtn_Click(object sender, EventArgs e)
        {
            if (onSearchPage && !string.IsNullOrEmpty(searchTextBox.Text))
            {
                var personSearchHtml = webBrowser1.Document.GetElementById("person-search").All;

                HtmlElement textBox = getElementByClassName(personSearchHtml, "form-control person-search-query");
                textBox.SetAttribute("value", searchTextBox.Text);

                HtmlElement searchButton = getElementByClassName(personSearchHtml, "btn btn-primary");
                searchButton.InvokeMember("click");
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            webBrowser1.Navigate(endpoint);
        }

        private void backBtn_Click(object sender, EventArgs e)
        {
            if (webBrowser1.CanGoBack)
            {
                webBrowser1.GoBack();
            }
        }

        private void forwardBtn_Click(object sender, EventArgs e)
        {
            if (webBrowser1.CanGoForward)
            {
                webBrowser1.GoForward();
            }
        }

        private HtmlElement getElementByClassName(HtmlElementCollection all, string name)
        {
            foreach (HtmlElement elem in all)
            {
                if (elem.GetAttribute("className") == name)
                    return elem;
            }
            return null;
        }

        private void textBtn_KeyPress(object sender, KeyPressEventArgs e)
        {
            if (e.KeyChar == (char)Keys.Return)
            {
                searchBtn_Click(sender, e);
            }
        }
    }
}