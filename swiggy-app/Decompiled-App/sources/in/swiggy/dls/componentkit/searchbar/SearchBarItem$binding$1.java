package in.swiggy.dls.componentkit.searchbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.dls.componentkit.databinding.g2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class SearchBarItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, g2> {
    public static final SearchBarItem$binding$1 b = new SearchBarItem$binding$1(2, g2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkSearchBarBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_search_bar, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.endActionContainer;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (frameLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.search_icon_iv;
            DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsIcon != null) {
                i2 = in.swiggy.dls.componentkit.g.search_icon_left_iv;
                DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsIcon2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.search_query_hint_layout;
                    SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                    if (searchQueryHintLayout != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.separator_view))) != null) {
                        i2 = in.swiggy.dls.componentkit.g.shoppingListIcon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (appCompatImageView != null) {
                            i2 = in.swiggy.dls.componentkit.g.voice_search_iv;
                            DlsIcon dlsIcon3 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsIcon3 != null) {
                                i2 = in.swiggy.dls.componentkit.g.voice_search_views;
                                Group group = (Group) com.facebook.appevents.c.u(viewGroup, i2);
                                if (group != null) {
                                    return new g2(viewGroup, frameLayout, dlsIcon, dlsIcon2, searchQueryHintLayout, viewU, appCompatImageView, dlsIcon3, group);
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
