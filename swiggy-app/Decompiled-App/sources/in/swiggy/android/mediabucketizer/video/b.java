package in.swiggy.android.mediabucketizer.video;

import android.net.Uri;
import androidx.work.impl.model.m;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.g0;
import kotlin.jvm.functions.c;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.commons.utils.videoutil.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f55633c = new Regex("w-(\\d+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f55634d = new Regex("h-(\\d+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f55635e = new Regex("h-(\\d+),");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Regex f55636f = new Regex("h-(\\d+),w-(\\d+)");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Regex f55637g = new Regex("w-(\\d+),h-(\\d+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Regex f55638h = new Regex("(?:^|[:,/])(?:f_webm|n-vf_webm)(?=,|/|$)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f55639a;
    public final c b;

    public b(m mVar, c cVar) {
        this.f55639a = mVar;
        this.b = cVar;
    }

    @Override // in.swiggy.android.commons.utils.videoutil.a
    public final Uri a(Uri uri) {
        String str;
        Object obj;
        String str2;
        int iA;
        Object failure;
        MatchGroup matchGroupA;
        String str3;
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        string.getClass();
        Regex regex = f55633c;
        n nVarB = regex.b(string);
        Integer intOrNull = (nVarB == null || (matchGroupA = nVarB.f87565c.a(1)) == null || (str3 = matchGroupA.f87539a) == null) ? null : StringsKt.toIntOrNull(str3);
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            ArrayList arrayList = (ArrayList) this.f55639a.b;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                IntRange intRange = ((in.swiggy.android.mediabucketizer.datastructure.a) it.next()).b;
                int i3 = intRange.f87487a;
                if (iIntValue <= intRange.b && i3 <= iIntValue) {
                    break;
                }
                i2++;
            }
            List listG = i2 == -1 ? EmptyList.f87280a : g0.G(arrayList.subList(0, i2 + 1));
            in.swiggy.android.mediabucketizer.datastructure.a aVar = (in.swiggy.android.mediabucketizer.datastructure.a) CollectionsKt.firstOrNull(listG);
            if (aVar != null) {
                double d2 = iIntValue;
                int iA2 = kotlin.math.c.a(1.7777777777777777d * d2);
                String str4 = f55638h.a(string) ? "f_webm" : "f-mp4";
                Iterator it2 = listG.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = string;
                        obj = null;
                        break;
                    }
                    Object next = it2.next();
                    int i4 = ((in.swiggy.android.mediabucketizer.datastructure.a) next).b.b;
                    if (iIntValue <= 0) {
                        str = string;
                        iA = iA2;
                    } else {
                        str = string;
                        iA = kotlin.math.c.a((((double) iA2) * ((double) i4)) / d2);
                        if (iA < 1) {
                            iA = 1;
                        }
                    }
                    try {
                        k kVar = Result.b;
                        failure = (Boolean) this.b.invoke(str4, Integer.valueOf(i4), Integer.valueOf(iA));
                        failure.getClass();
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (failure instanceof Result.Failure) {
                        failure = obj2;
                    }
                    if (((Boolean) failure).booleanValue()) {
                        obj = next;
                        break;
                    }
                    string = str;
                }
                in.swiggy.android.mediabucketizer.datastructure.a aVar2 = (in.swiggy.android.mediabucketizer.datastructure.a) obj;
                if (aVar2 == null || (str2 = aVar2.f55626a) == null) {
                    str2 = aVar.f55626a;
                }
                String strK = w.k("n-", str2);
                return Uri.parse(f55634d.replace(f55635e.replace(regex.replace(f55637g.replace(f55636f.replace(str, strK), strK), strK), ""), ""));
            }
        }
        return uri;
    }
}
