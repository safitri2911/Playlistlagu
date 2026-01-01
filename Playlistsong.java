import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

class Song {
    String title;
    String filePath; // lokasi file .wav
    Song next;

    public Song(String title, String filePath) {
        this.title = title;
        this.filePath = filePath;
        this.next = null;
    }
}

class Playlist {
    private Song head;

    // Menambahkan lagu ke akhir playlist
    public void addSong(String title, String filePath) {
        Song newSong = new Song(title, filePath);

        if (head == null) {
            head = newSong;
            System.out.println("🎧 Lagu pertama ditambahkan: \"" + title + "\"");
            return;
        }

        Song current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newSong;
        System.out.println("🎶 Lagu \"" + title + "\" berhasil ditambahkan ke playlist!");
    }

    // Menampilkan semua lagu
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("\n🚫 Playlist masih kosong!");
            return;
        }

        System.out.println("\n📀 Daftar Lagu di Playlist:");
        System.out.println("---------------------------------");
        Song current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.title + " (" + current.filePath + ")");
            current = current.next;
            index++;
        }
        System.out.println("---------------------------------");
        System.out.println("🎵 Total lagu: " + (index - 1));
    }

    // Memutar semua lagu satu per satu
    public void playAllSongs() {
        if (head == null) {
            System.out.println("\n Rewrite The Stars - James Arthur & Anne Marie ");
            System.out.println("\n Drunk Text - Keshi");
            System.out.println("\n 2002 - Anne Marie ");
            System.out.println("\n Unconditionaly - Katy Perry ");
            System.out.println("\n For The Rest Of My Life - Maher Zain ");
            System.out.println("\n Qalbi Fil Madinah - Maher Zain");
            return;
        }

        Song current = head;
        Scanner scanner = new Scanner(System.in);

        while (current != null) {
            System.out.println("\n▶️  Memutar: " + current.title);
            playMusic(current.filePath);

            System.out.println("⏸ Tekan ENTER untuk lanjut ke lagu berikutnya...");
            scanner.nextLine();
            current = current.next;
        }

        System.out.println("Semua lagu selesai diputar!");
    }

    // Fungsi untuk memutar file musik .wav
    private void playMusic(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("File " + filePath + " tidak ditemukan!");
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            System.out.println("🎶 Lagu sedang diputar...");

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Format audio tidak didukung (gunakan .wav)");
        } catch (IOException | LineUnavailableException e) {
            System.out.println("Gagal memutar lagu: " + e.getMessage());
        }
    }
}

public class Playlistsong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Playlist myPlaylist = new Playlist();

        System.out.println("SELAMAT DATANG DIPLAYER MUSIK");

        while (true) {
            System.out.println("\nPilih menu:");
            System.out.println("1. Tambah Lagu Baru");
            System.out.println("2. Tampilkan playlist");
            System.out.println("3. Putar semua lagu");
            System.out.println("4. Keluar");
            System.out.print("Pilihan Anda: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan judul lagu: ");
                    String judul = scanner.nextLine();
                    System.out.print("Masukkan nama file: ");
                    String fileName = scanner.nextLine();
                    myPlaylist.addSong(judul, fileName);
                    break;
                case 2:
                    myPlaylist.displayPlaylist();
                    break;
                case 3:
                    myPlaylist.playAllSongs();
                    break;
                case 4:
                    System.out.println("\n Terima kasih karna sudah mendengarkan musik");
                    scanner.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}
    

