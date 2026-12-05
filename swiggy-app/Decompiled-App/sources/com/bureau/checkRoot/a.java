package com.bureau.checkRoot;

import com.google.firebase.sessions.settings.RemoteSettings;
import io.michaelrocks.paranoid.Deobfuscator$checkRoot$Release;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f15684a;
    public static final String[] b;

    static {
        Deobfuscator$checkRoot$Release.getString(-252652717753L);
        Deobfuscator$checkRoot$Release.getString(-265537619641L);
        f15684a = new String[]{Deobfuscator$checkRoot$Release.getString(-299897358009L), Deobfuscator$checkRoot$Release.getString(-355731932857L), Deobfuscator$checkRoot$Release.getString(-428746376889L), Deobfuscator$checkRoot$Release.getString(-506055788217L), Deobfuscator$checkRoot$Release.getString(-536120559289L), Deobfuscator$checkRoot$Release.getString(-574775264953L), Deobfuscator$checkRoot$Release.getString(-630609839801L), Deobfuscator$checkRoot$Release.getString(-707919251129L), Deobfuscator$checkRoot$Release.getString(-802408531641L), Deobfuscator$checkRoot$Release.getString(-875422975673L), Deobfuscator$checkRoot$Release.getString(-987092125369L), Deobfuscator$checkRoot$Release.getString(-1047221667513L), Deobfuscator$checkRoot$Release.getString(-1081581405881L), Deobfuscator$checkRoot$Release.getString(-1111646176953L)};
        b = new String[]{Deobfuscator$checkRoot$Release.getString(-1137415980729L), Deobfuscator$checkRoot$Release.getString(-1171775719097L), Deobfuscator$checkRoot$Release.getString(-1223315326649L), Deobfuscator$checkRoot$Release.getString(-1279149901497L), Deobfuscator$checkRoot$Release.getString(-1334984476345L), Deobfuscator$checkRoot$Release.getString(-1386524083897L), Deobfuscator$checkRoot$Release.getString(-1412293887673L)};
    }

    public static String[] a() {
        Object[] array;
        ArrayList arrayList = new ArrayList(Arrays.asList(f15684a));
        String str = System.getenv(Deobfuscator$checkRoot$Release.getString(-209703044793L));
        if (str == null || Deobfuscator$checkRoot$Release.getString(-231177881273L).equals(str)) {
            array = arrayList.toArray(new String[0]);
        } else {
            String[] strArrSplit = str.split(Deobfuscator$checkRoot$Release.getString(-235472848569L));
            int length = strArrSplit.length;
            for (int i2 = 0; i2 < length; i2++) {
                String strConcat = strArrSplit[i2];
                if (!strConcat.endsWith(Deobfuscator$checkRoot$Release.getString(-244062783161L))) {
                    strConcat = strConcat.concat(RemoteSettings.FORWARD_SLASH_STRING);
                }
                if (!arrayList.contains(strConcat)) {
                    arrayList.add(strConcat);
                }
            }
            array = arrayList.toArray(new String[0]);
        }
        return (String[]) array;
    }
}
