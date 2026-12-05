package in.swiggy.dls.componentkit.searchbar.hint;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.h2;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class SearchQueryHintLayout$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, h2> {
    public static final SearchQueryHintLayout$binding$1 b = new SearchQueryHintLayout$binding$1(2, h2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkSearchQueryHintLayoutBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_search_query_hint_layout, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.pre_search_query_hint;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.dls.componentkit.g.search_query_hint1;
            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsTextView2 != null) {
                i2 = in.swiggy.dls.componentkit.g.search_query_hint2;
                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView3 != null) {
                    return new h2(viewGroup, dlsTextView, dlsTextView2, dlsTextView3);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
