package com.google.android.exoplayer2.extractor.mp4;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17416a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static CommentFrame a(int i2, com.bumptech.glide.util.a aVar) {
        int iD = aVar.d();
        if (aVar.d() == 1684108385) {
            aVar.B(8);
            String strM = aVar.m(iD - 16);
            return new CommentFrame("und", strM, strM);
        }
        String strB = com.google.android.exoplayer2.decoder.a.b(i2);
        LogInstrumentation.w("MetadataUtil", strB.length() != 0 ? "Failed to parse comment attribute: ".concat(strB) : new String("Failed to parse comment attribute: "));
        return null;
    }

    public static ApicFrame b(com.bumptech.glide.util.a aVar) {
        String str;
        int iD = aVar.d();
        if (aVar.d() != 1684108385) {
            LogInstrumentation.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iD2 = aVar.d() & 16777215;
        if (iD2 == 13) {
            str = "image/jpeg";
        } else {
            str = iD2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            a1.s(41, iD2, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        aVar.B(4);
        int i2 = iD - 16;
        byte[] bArr = new byte[i2];
        aVar.c(0, bArr, i2);
        return new ApicFrame(3, str, null, bArr);
    }

    public static TextInformationFrame c(int i2, com.bumptech.glide.util.a aVar, String str) {
        int iD = aVar.d();
        if (aVar.d() == 1684108385 && iD >= 22) {
            aVar.B(10);
            int iV = aVar.v();
            if (iV > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iV);
                String string = sb.toString();
                int iV2 = aVar.v();
                if (iV2 > 0) {
                    StringBuilder sb2 = new StringBuilder(string.length() + 12);
                    sb2.append(string);
                    sb2.append(RemoteSettings.FORWARD_SLASH_STRING);
                    sb2.append(iV2);
                    string = sb2.toString();
                }
                return new TextInformationFrame(str, null, string);
            }
        }
        String strB = com.google.android.exoplayer2.decoder.a.b(i2);
        LogInstrumentation.w("MetadataUtil", strB.length() != 0 ? "Failed to parse index/count attribute: ".concat(strB) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    public static TextInformationFrame d(int i2, com.bumptech.glide.util.a aVar, String str) {
        int iD = aVar.d();
        if (aVar.d() == 1684108385) {
            aVar.B(8);
            return new TextInformationFrame(str, null, aVar.m(iD - 16));
        }
        String strB = com.google.android.exoplayer2.decoder.a.b(i2);
        LogInstrumentation.w("MetadataUtil", strB.length() != 0 ? "Failed to parse text attribute: ".concat(strB) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static Id3Frame e(int i2, String str, com.bumptech.glide.util.a aVar, boolean z, boolean z2) {
        int iF = f(aVar);
        if (z2) {
            iF = Math.min(1, iF);
        }
        if (iF >= 0) {
            return z ? new TextInformationFrame(str, null, Integer.toString(iF)) : new CommentFrame("und", str, Integer.toString(iF));
        }
        String strB = com.google.android.exoplayer2.decoder.a.b(i2);
        LogInstrumentation.w("MetadataUtil", strB.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strB) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static int f(com.bumptech.glide.util.a aVar) {
        aVar.B(4);
        if (aVar.d() == 1684108385) {
            aVar.B(8);
            return aVar.q();
        }
        LogInstrumentation.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
