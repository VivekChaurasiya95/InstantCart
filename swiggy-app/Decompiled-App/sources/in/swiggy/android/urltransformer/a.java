package in.swiggy.android.urltransformer;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.commons.utils.urltransformer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f67938a = new Regex("w_(\\d+)");
    public static final Regex b = new Regex("h_(\\d+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f67939c = new Regex("h_(\\d+),\\s*w_(\\d+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f67940d = new Regex("w_(\\d+),\\s*h_(\\d+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f67941e = new Regex("du_(\\d+)");

    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0142 A[SYNTHETIC] */
    @Override // in.swiggy.android.commons.utils.urltransformer.a
    public final Uri b(Uri uri) {
        Regex regex;
        String strPrevious;
        Iterator it;
        boolean z;
        String strT;
        String str = null;
        if (uri == null) {
            return null;
        }
        Uri.Builder builderAuthority = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority());
        builderAuthority.getClass();
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        ListIterator<String> listIterator = pathSegments.listIterator(pathSegments.size());
        do {
            boolean zHasPrevious = listIterator.hasPrevious();
            regex = f67941e;
            if (!zHasPrevious) {
                strPrevious = null;
                break;
            }
            strPrevious = listIterator.previous();
        } while (!regex.a(strPrevious));
        String str2 = strPrevious;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = pathSegments.iterator();
        while (it2.hasNext()) {
            String strB0 = (String) it2.next();
            if (regex.a(strB0)) {
                strB0 = str;
            } else {
                boolean z2 = false;
                boolean zK = StringsKt.K(strB0, "q_auto", false);
                Regex regex2 = f67940d;
                Regex regex3 = f67939c;
                Regex regex4 = b;
                Regex regex5 = f67938a;
                if (zK || regex5.f(strB0) || regex4.f(strB0) || regex3.f(strB0) || regex2.f(strB0) || StringsKt.K(strB0, "f-mp4", false) || StringsKt.K(strB0, "f_webm", false)) {
                    ArrayList arrayListK0 = CollectionsKt.k0(str2, StringsKt__StringsKt.split$default(strB0, new String[]{","}, false, 0, 6, null));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayListK0.iterator();
                    while (it3.hasNext()) {
                        String str3 = (String) it3.next();
                        if (str3 == null) {
                            z = z2;
                        } else {
                            if (str3.equals("f-mp4")) {
                                it3 = it3;
                                it2 = it2;
                                z = z2;
                                strT = "f-mp4";
                            } else {
                                if (str3.equals("q_auto:eco")) {
                                    strT = "n-vq_eco";
                                } else if (str3.equals("q_auto")) {
                                    strT = "n-vq_auto";
                                } else if (str3.equals("f_webm")) {
                                    strT = "n-vf_webm";
                                } else if (regex.a(str3)) {
                                    strT = "n-v".concat(str3);
                                } else if (regex5.f(str3) || regex4.f(str3) || regex3.f(str3) || regex2.f(str3)) {
                                    it3 = it3;
                                    it2 = it2;
                                    z = false;
                                    strT = x.t(str3, "_", "-", false);
                                } else {
                                    z = false;
                                }
                                it3 = it3;
                                it2 = it2;
                                z = false;
                            }
                            if (strT != null) {
                                arrayList2.add(strT);
                            }
                            z2 = z;
                            it3 = it3;
                            it2 = it2;
                        }
                        strT = null;
                        if (strT != null) {
                            arrayList2.add(strT);
                        }
                        z2 = z;
                        it3 = it3;
                        it2 = it2;
                    }
                    it = it2;
                    strB0 = CollectionsKt.b0(arrayList2, ",", "tr:", null, null, 60);
                }
                if (strB0 != null) {
                    arrayList.add(strB0);
                }
                it2 = it;
                str = null;
            }
            it = it2;
            if (strB0 != null) {
                arrayList.add(strB0);
            }
            it2 = it;
            str = null;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            builderAuthority.appendEncodedPath((String) it4.next());
        }
        return builderAuthority.build();
    }
}
