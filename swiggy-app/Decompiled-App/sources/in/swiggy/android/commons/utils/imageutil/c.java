package in.swiggy.android.commons.utils.imageutil;

import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f31981a = a0.j("swiggy", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, "upload");
    public static final Set b = x.U(new String[]{"q", "w", "h", "f", "fl", "c", "ac", "vc", "br", "so", "eo", "e", "g", "ar", "b", "t"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f31982c = a0.j("n-vf_", "n-vq_", "n-vw_");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f31983d = x.U(new String[]{"mp4", "webm", "mov", "avi", "mkv"});

    public static String a(String str) {
        String str2;
        str.getClass();
        String string = StringsKt.u0(str).toString();
        if (string.length() != 0) {
            Uri uri = Uri.parse(string);
            int i2 = 0;
            int i3 = 1;
            boolean z = (uri.getScheme() == null || uri.getHost() == null) ? false : true;
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            List listD0 = StringsKt.d0(path, new char[]{IOUtils.DIR_SEPARATOR_UNIX});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            List list = f31981a;
            Iterator it = CollectionsKt___CollectionsKt.K(arrayList, list.size(), 1, false).iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (Intrinsics.e((List) it.next(), list)) {
                    break;
                }
                i4++;
            }
            if (i4 < 0) {
                if (!z) {
                    return Uri.decode(string);
                }
                String host = uri.getHost();
                if (host == null) {
                    host = "";
                }
                boolean z2 = host.equals("media-assets.swiggy.com") || kotlin.text.x.p(host, "-media-assets.swiggy.com", false);
                String str3 = (String) CollectionsKt.d0(arrayList);
                if (str3 != null) {
                    String lowerCase = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, str3, "").toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (f31983d.contains(lowerCase)) {
                        i2 = 1;
                    }
                }
                if (Intrinsics.e(uri.getScheme(), "https") && z2 && i2 != 0 && !Intrinsics.e(CollectionsKt.firstOrNull(arrayList), "swiggy") && uri.getQuery() == null && uri.getFragment() == null && !b(arrayList)) {
                    return CollectionsKt.b0(arrayList, RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                }
            } else if (list.size() + i4 < arrayList.size()) {
                List listP = CollectionsKt.P(arrayList, list.size() + i4);
                if (!b(listP)) {
                    ArrayList arrayList2 = new ArrayList();
                    boolean z3 = false;
                    for (Object obj2 : listP) {
                        if (z3) {
                            arrayList2.add(obj2);
                        } else if (!c((String) obj2)) {
                            arrayList2.add(obj2);
                            z3 = true;
                        }
                    }
                    String str4 = (String) CollectionsKt.firstOrNull(arrayList2);
                    if (str4 == null || !d(str4)) {
                        String str5 = (String) CollectionsKt.firstOrNull(arrayList2);
                        if (str5 == null || !kotlin.text.x.x(str5, "du_", false) || (str2 = (String) CollectionsKt.W(1, arrayList2)) == null || !d(str2)) {
                            i3 = -1;
                        }
                    } else {
                        i3 = 0;
                    }
                    if (i3 >= 0) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : arrayList2) {
                            int i5 = i2 + 1;
                            if (i2 < 0) {
                                a0.p();
                                throw null;
                            }
                            if (i2 != i3) {
                                arrayList3.add(obj3);
                            }
                            i2 = i5;
                        }
                        arrayList2 = arrayList3;
                    }
                    ArrayList arrayList4 = !arrayList2.isEmpty() ? arrayList2 : null;
                    if (arrayList4 != null) {
                        return CollectionsKt.b0(arrayList4, RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                    }
                }
            }
        }
        return null;
    }

    public static boolean b(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!c((String) obj)) {
                break;
            }
            arrayList.add(obj);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List<String> listD0 = StringsKt.d0(StringsKt.X((String) it.next(), "tr:"), new char[]{','});
                if (!(listD0 instanceof Collection) || !listD0.isEmpty()) {
                    for (String str : listD0) {
                        if (kotlin.text.x.x(str, "n-vw_", false) && str.length() > 5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean c(String str) {
        if (!kotlin.text.x.x(str, "tr:", false)) {
            List listD0 = StringsKt.d0(str, new char[]{','});
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                for (String str2 : arrayList) {
                    int iQ = StringsKt.Q(str2, '_', 0, 6);
                    if (!kotlin.text.x.x(str2, "tr:", false)) {
                        List list = f31982c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (kotlin.text.x.x(str2, (String) it.next(), false)) {
                                    }
                                }
                            }
                        }
                        if (iQ < 0 || !b.contains(str2.substring(0, iQ))) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean d(String str) {
        if (str.length() > 1 && str.charAt(0) == 'v') {
            String strD = b0.D(1, str);
            for (int i2 = 0; i2 < strD.length(); i2++) {
                if (Character.isDigit(strD.charAt(i2))) {
                }
            }
            return true;
        }
        return false;
    }
}
