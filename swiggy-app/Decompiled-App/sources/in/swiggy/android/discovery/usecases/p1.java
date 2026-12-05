package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42933a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42934c;

    public /* synthetic */ p1(int i2, Object obj, Object obj2) {
        this.f42933a = i2;
        this.b = obj;
        this.f42934c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42933a;
        Object objInvoke = null;
        Object obj2 = this.f42934c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                t1 t1Var = (t1) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((ObservableBoolean) obj3).f(false);
                if (zBooleanValue) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(t1Var), null, null, new PathwayUseCase$setOnBoardingData$1$1(t1Var, null), 3);
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(t1Var), null, null, new PathwayUseCase$setOnBoardingData$1$2(t1Var, null), 3);
                }
                return Unit.f87273a;
            case 1:
                final o0 o0Var = (o0) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final BottomBarEntity bottomBarEntity = (BottomBarEntity) obj;
                bottomBarEntity.getClass();
                String title = bottomBarEntity.getData().getTitle();
                String link = bottomBarEntity.getData().getCta().getLink();
                Function2 function2 = new Function2() { // from class: in.swiggy.android.discovery.usecases.i0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        String strT;
                        List<String> listPathSegments;
                        String host;
                        String str = (String) obj4;
                        String str2 = (String) obj5;
                        str.getClass();
                        str2.getClass();
                        if (kotlin.text.x.x(str2, "swiggy://", false)) {
                            strT = kotlin.text.x.t(str2, "swiggy://", "https://www.swiggy.com/", false);
                        } else if (kotlin.text.x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            strT = kotlin.text.x.t(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                        } else if (kotlin.text.x.x(str2, "toing://", false)) {
                            strT = kotlin.text.x.t(str2, "toing://", "https://www.swiggy.com/", false);
                        } else {
                            strT = kotlin.text.x.x(str2, "instamart://", false) ? kotlin.text.x.t(str2, "instamart://", "https://www.swiggy.com/", false) : str2;
                        }
                        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                        String strSubstring = "";
                        if (kotlin.text.x.x(str2, "swiggy://", false) || kotlin.text.x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str2, "instamart://", false) || kotlin.text.x.x(str2, "swiggydiners://", false) || kotlin.text.x.x(str2, "toing://", false)) {
                            try {
                                int length = str2.length();
                                int iQ = StringsKt.Q(str2, ':', 0, 6);
                                int i3 = iQ + 2;
                                if (length > i3 && str2.charAt(iQ + 1) == '/' && str2.charAt(i3) == '/') {
                                    int i4 = iQ + 3;
                                    int i5 = i4;
                                    while (i5 < length) {
                                        char cCharAt = str2.charAt(i5);
                                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                            break;
                                        }
                                        i5++;
                                    }
                                    strSubstring = str2.substring(i4, i5);
                                }
                            } catch (Exception unused) {
                            }
                        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                            strSubstring = host;
                        }
                        if (httpUrlV != null) {
                            httpUrlV.query();
                        }
                        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        } else {
                            new ArrayList(listPathSegments);
                        }
                        if (httpUrlV != null) {
                            httpUrlV.encodedPath();
                        }
                        if (strSubstring.equals("discovery")) {
                            in.swiggy.android.itemcollection.quicks.analytics.a aVar = o0Var.y1;
                            if (aVar == null) {
                                Intrinsics.l("analyticsEventHandler");
                                throw null;
                            }
                            aVar.f55333c = str;
                        }
                        return Boolean.valueOf(arrayList.add(bottomBarEntity));
                    }
                };
                if (title != null && link != null) {
                    objInvoke = function2.invoke(title, link);
                }
                return (Boolean) objInvoke;
            default:
                k1 k1Var = (k1) obj3;
                arrow.core.d dVar = (arrow.core.d) obj2;
                if (((Boolean) obj).booleanValue()) {
                    q qVar = k1Var.o;
                    k1Var.f42871k.invoke();
                    in.swiggy.android.repositories.listing.d dVar2 = k1Var.n;
                    ArrayList arrayList2 = dVar2.f62807h;
                    ArrayList arrayList3 = dVar2.f62805f;
                    arrayList2.getClass();
                    k1Var.O = in.swiggy.android.mxn.feature.filters.a.f(arrayList2);
                    k1Var.D = in.swiggy.android.mxn.feature.filters.a.b(arrayList3);
                    k1Var.E = in.swiggy.android.mxn.feature.filters.a.e(arrayList3);
                    arrayList3.getClass();
                    k1Var.J.putAll(in.swiggy.android.mxn.feature.filters.a.g(dVar, arrayList3));
                    ArrayList arrayList4 = dVar2.f62807h;
                    arrayList4.getClass();
                    boolean zH = in.swiggy.android.mxn.feature.filters.a.h(arrayList4);
                    HashMap map = k1Var.D;
                    boolean z = true;
                    if (!com.facebook.appevents.j.C(Boolean.valueOf(map == null || map.isEmpty())) && zH && qVar.o() != LayoutType.DINEOUT && qVar.o() != LayoutType.EVENTS) {
                        z = false;
                    }
                    k1Var.L = z;
                    k1Var.F = false;
                    k1Var.f42872l.invoke(ApiSource.Filters);
                }
                return Unit.f87273a;
        }
    }
}
