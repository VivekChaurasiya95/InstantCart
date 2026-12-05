package in.swiggy.android.widget.commons;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class d extends in.swiggy.android.listingkit.widgets.d {

    @NotNull
    public static final c Companion = new c();

    @NotNull
    public static final String MENU_CTA_TYPE = "menu";

    @NotNull
    public static final String MENU_DEEPLINK_PREFIX = "swiggy://menu?";
    private boolean isFakeItem;
    private in.swiggy.android.apputils.relevance.interfaces.a orchestratorProvider;
    private final int placeHolderImageRes = com.bumptech.glide.d.Q();

    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    public void checkForRelevanceWidgetApplicable(@NotNull String str, String str2) {
        String lowerCase;
        in.swiggy.android.mxn.relevance.a aVar;
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase2 = str.toLowerCase(locale);
        lowerCase2.getClass();
        Locale locale2 = Locale.getDefault();
        locale2.getClass();
        String lowerCase3 = "deeplink".toLowerCase(locale2);
        lowerCase3.getClass();
        if (lowerCase2.equals(lowerCase3)) {
            if (!StringsKt.K(str2 == null ? "" : str2, MENU_DEEPLINK_PREFIX, false)) {
                Locale locale3 = Locale.getDefault();
                locale3.getClass();
                lowerCase = str.toLowerCase(locale3);
                lowerCase.getClass();
                if (!lowerCase.equals("menu")) {
                    return;
                }
            }
        } else {
            Locale locale4 = Locale.getDefault();
            locale4.getClass();
            lowerCase = str.toLowerCase(locale4);
            lowerCase.getClass();
            if (!lowerCase.equals("menu")) {
                return;
            }
        }
        in.swiggy.android.apputils.relevance.interfaces.a orchestratorProvider = getOrchestratorProvider();
        if (orchestratorProvider != null) {
            in.swiggy.android.mxn.relevance.d dVar = (in.swiggy.android.mxn.relevance.d) orchestratorProvider;
            Relevance relevance = dVar.f60039a;
            if (relevance != null) {
                if (in.swiggy.android.mxn.relevance.c.f60038a[relevance.getType().ordinal()] == 1) {
                    if (dVar.f60044g == null && str2 != null) {
                        in.swiggy.android.mxn.relevance.a aVar2 = new in.swiggy.android.mxn.relevance.a(dVar.b, dVar.f60039a, dVar.f60040c, str2, dVar.f60041d, dVar.f60042e);
                        dVar.f60044g = aVar2;
                        dagger.b bVar = dVar.f60043f;
                        if (bVar == null) {
                            Intrinsics.l("hybridOrchestratorMembersInjector");
                            throw null;
                        }
                        bVar.injectMembers(aVar2);
                    }
                    aVar = dVar.f60044g;
                } else {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                in.swiggy.android.apputils.relevance.interfaces.b bVar2 = aVar.f60027c;
                in.swiggy.android.widget.commons.relevance.b bVarE = aVar.e();
                int i2 = bVarE.f69623c;
                int i3 = bVarE.b;
                if (i2 >= i3 && bVarE.f69624d >= i3) {
                    bVar2.h(aVar.f60026a);
                    in.swiggy.android.apputils.relevance.interfaces.b.f(bVar2, aVar.d(), WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS, 1);
                } else {
                    in.swiggy.android.mxn.feature.menu.a aVar3 = aVar.f60031g;
                    if (aVar3 == null) {
                        Intrinsics.l("menuCallbacksObservable");
                        throw null;
                    }
                    ((HashSet) aVar3.b).add(aVar);
                }
                if (((Boolean) aVar.w.getF87262a()).booleanValue()) {
                    in.swiggy.android.mxn.feature.menu.a aVar4 = aVar.f60031g;
                    if (aVar4 != null) {
                        ((HashSet) aVar4.b).add(aVar);
                    } else {
                        Intrinsics.l("menuCallbacksObservable");
                        throw null;
                    }
                }
            }
        }
    }

    public in.swiggy.android.apputils.relevance.interfaces.a getOrchestratorProvider() {
        return this.orchestratorProvider;
    }

    public int getPlaceHolderImageRes() {
        return this.placeHolderImageRes;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
    }

    public boolean isFakeItem() {
        return this.isFakeItem;
    }

    public void setFakeItem(boolean z) {
        this.isFakeItem = z;
    }

    public void setOrchestratorProvider(in.swiggy.android.apputils.relevance.interfaces.a aVar) {
        this.orchestratorProvider = aVar;
    }

    public final int visibility() {
        return isFakeItem() ? 4 : 0;
    }
}
