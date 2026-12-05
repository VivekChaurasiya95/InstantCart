package io.ktor.client.plugins;

import java.nio.charset.Charset;
import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86032a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f86032a) {
            case 0:
                Charset charset = (Charset) obj;
                charset.getClass();
                String strName = charset.name();
                strName.getClass();
                Charset charset2 = (Charset) obj2;
                charset2.getClass();
                String strName2 = charset2.name();
                strName2.getClass();
                return strName.compareTo(strName2);
            default:
                return kotlin.comparisons.a.b((Float) ((Pair) obj2).b, (Float) ((Pair) obj).b);
        }
    }
}
