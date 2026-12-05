package in.swiggy.dls.componentkit.view.pageIndicator;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.s1;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class PageNumberIndicator$binding$2$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, s1> {
    public static final PageNumberIndicator$binding$2$1 b = new PageNumberIndicator$binding$2$1(2, s1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkPageNumberIndicatorBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_page_number_indicator, viewGroup);
        int i2 = g.btnNext;
        ImageButton imageButton = (ImageButton) com.facebook.appevents.c.u(viewGroup, i2);
        if (imageButton != null) {
            i2 = g.btnPrevious;
            ImageButton imageButton2 = (ImageButton) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageButton2 != null) {
                i2 = g.currentPageCount;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = g.totalPageCount;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        return new s1(viewGroup, imageButton, imageButton2, dlsTextView, dlsTextView2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
