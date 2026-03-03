using System;

/************************************************
 klasa: StringTools
 opis: Klasa zawiera statyczne metody narzędziowe
       do analizy i modyfikacji łańcuchów znaków.
 metody: CountVowels - zwraca liczbę samogłosek w tekście
         RemoveDuplicates - zwraca tekst bez sąsiadujących duplikatów
 autor: TU_WPISZ_SWÓJ_NUMER_ZDAJĄCEGO
************************************************/

public static class StringTools
{
    // Metoda licząca samogłoski
    public static int CountVowels(string text)
    {
        if (string.IsNullOrEmpty(text))
            return 0;

        string vowels = "aąeęiouóyAĄEĘIOUÓY";
        int count = 0;

        foreach (char c in text)
        {
            if (vowels.Contains(c))
                count++;
        }

        return count;
    }

    // Metoda usuwająca powtórzenia obok siebie
    public static string RemoveDuplicates(string text)
    {
        if (string.IsNullOrEmpty(text))
            return "";

        string result = text[0].ToString();

        for (int i = 1; i < text.Length; i++)
        {
            if (text[i] != text[i - 1])
                result += text[i];
        }

        return result;
    }
}

class Program
{
    static void Main()
    {
        Console.WriteLine("Podaj tekst:");
        string input = Console.ReadLine();

        int vowels = StringTools.CountVowels(input);
        string noDuplicates = StringTools.RemoveDuplicates(input);

        Console.WriteLine("Liczba samogłosek: " + vowels);
        Console.WriteLine("Tekst bez duplikatów: " + noDuplicates);

        Console.ReadKey();
    }
}