using DT2;
using System.Diagnostics;
using System.Windows;

namespace DT3
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        public UrlTesterModel urlTesterModel = new UrlTesterModel();
        // Aufgabe 3
        //int Size;
        //int Time;

        public MainWindow()
        {
            InitializeComponent();
            DataContext = urlTesterModel;
        }

        // Aufgabe 4
        private void GetUrlButton_Click(object sender, RoutedEventArgs e)
        {
        }

        // Aufgabe 3
        //private void GetUrlButton_Click(object sender, RoutedEventArgs e)
        //{
        //urlTesterModel.Url = UrlText.Text;
        //var urlTester = new UrlTester();
        //var stopWatch = new Stopwatch();

        //urlTester.PageStart += url => stopWatch.Start();
        //urlTester.PageLoaded += (url, size) =>
        //{
        //    stopWatch.Stop();

        //    Dispatcher.Invoke(() =>
        //    {
        //        Size = size;
        //        Time = (int)stopWatch.ElapsedMilliseconds;
        //    });
        //};

        //urlTester.GetUrlAsync(UrlText.Text);
        //}

        // Aufgabe 1 + 2
        //private void GetUrlButton_Click(object sender, RoutedEventArgs e)
        //{
        //    //urlTesterModel.Url = UrlText.Text;
        //    var urlTester = new UrlTester();
        //    var stopWatch = new Stopwatch();

        //    urlTester.PageStart += url => stopWatch.Start();
        //    urlTester.PageLoaded += (url, size) =>
        //    {
        //        stopWatch.Stop();

        //        Dispatcher.Invoke(() =>
        //        {
        //            LoadedBytes.Text = $"{size} bytes";
        //            LoadingTime.Text = $"{stopWatch.ElapsedMilliseconds} ms";
        //            LoadingProgressBar.Value = stopWatch.ElapsedMilliseconds;
        //        });
        //    };

        //    urlTester.GetUrlAsync(UrlText.Text);
        //}
    }
}
