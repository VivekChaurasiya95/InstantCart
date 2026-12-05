package in.swiggy.localsearch.extensions;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f85070a = new Regex("[ ,./-]");

    public static final ArrayList a(String str) {
        str.getClass();
        List<String> listI = f85070a.i(str);
        ArrayList arrayList = new ArrayList(b0.q(listI, 10));
        for (String str2 : listI) {
            str2.getClass();
            arrayList.add(StringsKt.v0(str2, SafeJsonPrimitive.NULL_CHAR, FilenameUtils.EXTENSION_SEPARATOR, ','));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str3 = (String) obj;
            if (!StringsKt.T(str3) && str3.length() > 1) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
