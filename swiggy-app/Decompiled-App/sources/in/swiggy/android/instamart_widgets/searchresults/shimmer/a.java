package in.swiggy.android.instamart_widgets.searchresults.shimmer;

import androidx.databinding.ObservableField;
import com.bumptech.glide.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.c;
import in.swiggy.android.searchresults.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a, in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.b, in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f54900a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f54901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f54902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f54903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f54904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f54905g;

    public a(IFeatureFlags iFeatureFlags, List list, q qVar) {
        qVar.getClass();
        this.f54900a = iFeatureFlags;
        this.b = qVar;
        this.f54901c = new ObservableField();
        this.f54902d = new ObservableField();
        this.f54903e = new ObservableField();
        this.f54904f = new ArrayList();
        this.f54905g = new ArrayList();
        a(list);
    }

    public final void a(List list) {
        ArrayList arrayList = this.f54904f;
        arrayList.clear();
        ArrayList arrayList2 = this.f54905g;
        arrayList2.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"\n"}, false, 2, 2, null);
            if (listSplit$default.size() == 2) {
                String string = StringsKt.u0((String) listSplit$default.get(0)).toString();
                String string2 = StringsKt.u0((String) listSplit$default.get(1)).toString();
                if (string.length() > 0 && string2.length() > 0) {
                    arrayList.add(string);
                    arrayList2.add(string2);
                }
            }
        }
        if ((arrayList.isEmpty() || arrayList2.isEmpty()) && !list.isEmpty()) {
            arrayList.clear();
            arrayList2.clear();
            String value = this.f54900a.getValue("android_search_loading_messages_combined");
            if (value == null) {
                value = "[[\"Hang tight\\n figuring out the best results...\",\"Finding what fits best\\n matching your search perfectly\",\"Getting closer\\n refining your matches\",\"Almost there\\n lining up the most relevant picks\"],[\"Hold on\\n matching you with the right products\",\"Finding top options\\n Just a moment more…\",\"Comparing features and options\\n that match your intent\",\"Just about ready\\n your personalized results are on the way\"],[\"Hold tight\\n we're decoding your query\",\"Making sense of it all\\n Smart matches on the way\",\"Filtering out the noise\\n keeping only the good stuff\",\"Got a few more checks to run\\n nearly done\"],[\"Sit tight\\n smart results coming up\",\"Surfacing best results\\n Polishing up the list\",\"Validating results\\n that align with what you asked\",\"Wrapping up your results\\n will show up in seconds\"]]";
            }
            try {
                JSONArray jSONArray = new JSONArray(value);
                Random.Default r10 = Random.f87473a;
                int length = jSONArray.length();
                r10.getClass();
                JSONArray jSONArray2 = jSONArray.getJSONArray(Random.b.c(length));
                ArrayList arrayList3 = new ArrayList();
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString = jSONArray2.optString(i2, "");
                    strOptString.getClass();
                    String string3 = StringsKt.u0(strOptString).toString();
                    if (string3.length() > 0) {
                        arrayList3.add(string3);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((String) it2.next(), new String[]{"\n"}, false, 2, 2, null);
                    if (listSplit$default2.size() == 2) {
                        String string4 = StringsKt.u0((String) listSplit$default2.get(0)).toString();
                        String string5 = StringsKt.u0((String) listSplit$default2.get(1)).toString();
                        if (string4.length() > 0 && string5.length() > 0) {
                            arrayList.add(string4);
                            arrayList2.add(string5);
                        }
                    }
                }
            } catch (Exception unused) {
                arrayList.clear();
                arrayList2.clear();
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableField observableField = this.f54901c;
        observableField.f(null);
        this.f54902d.f(null);
        this.f54903e.f(null);
        c cVar = new c();
        cVar.f55050a = false;
        observableField.f(cVar);
        f.n(500L, new d(this, 5));
    }
}
