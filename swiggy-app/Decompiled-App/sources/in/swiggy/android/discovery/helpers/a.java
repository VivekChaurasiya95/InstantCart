package in.swiggy.android.discovery.helpers;

import android.content.SharedPreferences;
import androidx.collection.g;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.category.h;
import in.swiggy.android.discovery.category.p;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.mvvm.home.viewmodel.c0;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f41991a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f41992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f41993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f41994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f41995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f41997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f41998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f41999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f42000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42001l;

    public a(dagger.a aVar, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, c0 c0Var, in.swiggy.android.deeplink.interfaces.b bVar) {
        c0Var.getClass();
        this.f41991a = aVar;
        this.b = iFeatureFlags;
        this.f41992c = sharedPreferences;
        this.f41993d = c0Var;
        this.f41994e = bVar;
        this.f41995f = new g(0);
        this.f41997h = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(2));
        this.f41998i = new g(0);
        this.f41999j = "";
        this.f42000k = "";
    }

    public static String b(String str) {
        String str2 = "restaurantList";
        if (!StringsKt.K(str, "restaurantList", true)) {
            str2 = "dineout";
            if (!StringsKt.K(str, "dineout", true)) {
                str2 = "instamart";
                if (!StringsKt.K(str, "instamart", true)) {
                    str2 = "";
                }
            }
        }
        return str2.concat("_home_revamp");
    }

    public final boolean a() {
        h hVarX3 = this.f41993d.X3();
        ArrayList arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) hVarX3.f41664f.get())).h();
        if (arrayListH != null && !arrayListH.isEmpty() && arrayListH.size() > 1) {
            boolean z = n.f42264a;
            SharedPreferences sharedPreferences = hVarX3.f41666h;
            sharedPreferences.getClass();
            int i2 = sharedPreferences.getInt("ftue_v2_seen_count", 0);
            String value = hVarX3.f41665g.getValue("android_hp_revamp_v2_frequency_count");
            if (value == null) {
                value = "1";
            }
            if (i2 < j.S(-1, value)) {
                p pVar = hVarX3.U;
                if (j.O(pVar != null ? pVar.getIsEnabled() : null, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(String str) {
        this.f42000k = str;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0235  */
    /* JADX WARN: Code duplicated, block: B:132:0x023c  */
    /* JADX WARN: Code duplicated, block: B:134:0x023f  */
    /* JADX WARN: Code duplicated, block: B:136:0x024d  */
    /* JADX WARN: Code duplicated, block: B:140:0x025d  */
    /* JADX WARN: Code duplicated, block: B:142:0x026b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0275  */
    /* JADX WARN: Code duplicated, block: B:147:0x0289  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:157:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:171:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x026f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final boolean d(String str, boolean z) {
        ArrayList<BottomBarEntity> arrayListH;
        String link;
        ArrayList arrayListH2;
        BottomBarEntity bottomBarEntity;
        String link2;
        g gVar;
        Integer num;
        Integer numValueOf;
        String strT;
        List<String> listPathSegments;
        String host;
        if (str != null) {
            this.f41999j = str;
            dagger.a aVar = this.f41991a;
            boolean zU = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).u();
            String strSubstring = "";
            SharedPreferences sharedPreferences = this.f41992c;
            if (zU) {
                String strB = b(str);
                boolean z2 = this.f42001l;
                c0 c0Var = this.f41993d;
                if (z2) {
                    if (!a() || c0Var.X3().A0) {
                        in.swiggy.android.discovery.category.c cVarS3 = c0Var.S3();
                        if (!((Boolean) cVarS3.u.getF87262a()).booleanValue() || ((Number) cVarS3.p.getF87262a()).intValue() < ((Number) cVarS3.r.getF87262a()).intValue() || c0Var.S3().t) {
                            this.f41996g = true;
                        } else {
                            this.f41996g = c0Var.X3().A0;
                        }
                    } else {
                        this.f41996g = false;
                    }
                }
                g gVar2 = this.f41998i;
                if (gVar2.get(strB) == null) {
                    gVar2.put(strB, Integer.valueOf(sharedPreferences.getInt(strB, 0)));
                }
                Integer num2 = (Integer) gVar2.get(strB);
                int iIntValue = num2 != null ? num2.intValue() : 0;
                String value = this.b.getValue(((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).D() ? "android_bb_animation_count_v2" : "android_bb_animation_count");
                ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).D();
                if (iIntValue < j.S(j.S(-1, "10"), value)) {
                    if ((c0Var.S3().t || a()) && !this.f41996g) {
                        String str2 = this.f41999j;
                        if (!Intrinsics.e(str2, this.f42000k)) {
                            Iterable iterableH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                            if (iterableH == null) {
                                iterableH = EmptyList.f87280a;
                            }
                            Iterable iterable = iterableH;
                            boolean z3 = iterable instanceof Collection;
                            in.swiggy.android.deeplink.interfaces.b bVar = this.f41994e;
                            if (z3 && ((Collection) iterable).isEmpty()) {
                                arrayListH2 = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                                if (arrayListH2 != null) {
                                    bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayListH2);
                                } else {
                                    bottomBarEntity = null;
                                }
                                if (bottomBarEntity != null) {
                                    arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                                    if (arrayListH != null) {
                                        for (BottomBarEntity bottomBarEntity2 : arrayListH) {
                                            link = bottomBarEntity2.getData().getCta().getLink();
                                            if (link == null) {
                                                link = "";
                                            }
                                            if (Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link), str2)) {
                                            }
                                        }
                                        gVar = this.f41995f;
                                        if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                            gVar.put(strB, Boolean.FALSE);
                                            num = (Integer) gVar2.get(strB);
                                            if (num != null) {
                                                numValueOf = Integer.valueOf(num.intValue() + 1);
                                            } else {
                                                numValueOf = null;
                                            }
                                            gVar2.put(strB, numValueOf);
                                            kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                            return true;
                                        }
                                    } else {
                                        gVar = this.f41995f;
                                        if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                            gVar.put(strB, Boolean.FALSE);
                                            num = (Integer) gVar2.get(strB);
                                            if (num != null) {
                                                numValueOf = Integer.valueOf(num.intValue() + 1);
                                            } else {
                                                numValueOf = null;
                                            }
                                            gVar2.put(strB, numValueOf);
                                            kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                            return true;
                                        }
                                    }
                                } else {
                                    link2 = bottomBarEntity.getData().getCta().getLink();
                                    if (link2 == null) {
                                        link2 = "";
                                    }
                                    if (!Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link2), str2)) {
                                        arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                                        if (arrayListH != null) {
                                            while (r1.hasNext()) {
                                                link = bottomBarEntity2.getData().getCta().getLink();
                                                if (link == null) {
                                                    link = "";
                                                }
                                                if (Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link), str2)) {
                                                }
                                            }
                                            gVar = this.f41995f;
                                            if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                                gVar.put(strB, Boolean.FALSE);
                                                num = (Integer) gVar2.get(strB);
                                                if (num != null) {
                                                    numValueOf = Integer.valueOf(num.intValue() + 1);
                                                } else {
                                                    numValueOf = null;
                                                }
                                                gVar2.put(strB, numValueOf);
                                                kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                                return true;
                                            }
                                        } else {
                                            gVar = this.f41995f;
                                            if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                                gVar.put(strB, Boolean.FALSE);
                                                num = (Integer) gVar2.get(strB);
                                                if (num != null) {
                                                    numValueOf = Integer.valueOf(num.intValue() + 1);
                                                } else {
                                                    numValueOf = null;
                                                }
                                                gVar2.put(strB, numValueOf);
                                                kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                                return true;
                                            }
                                        }
                                    }
                                }
                            } else {
                                Iterator it = iterable.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        arrayListH2 = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                                        if (arrayListH2 != null) {
                                            bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayListH2);
                                        } else {
                                            bottomBarEntity = null;
                                        }
                                        if (bottomBarEntity != null) {
                                            link2 = bottomBarEntity.getData().getCta().getLink();
                                            if (link2 == null) {
                                                link2 = "";
                                            }
                                            if (!Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link2), str2)) {
                                            }
                                        }
                                    } else if (((BottomBarEntity) it.next()).getData().getPreSelectedTab()) {
                                    }
                                    arrayListH = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).h();
                                    if (arrayListH != null) {
                                        while (r1.hasNext()) {
                                            link = bottomBarEntity2.getData().getCta().getLink();
                                            if (link == null) {
                                                link = "";
                                            }
                                            if (Intrinsics.e(((in.swiggy.android.deeplinks.a) bVar).e(link), str2) || !bottomBarEntity2.getData().getPreSelectedTab()) {
                                            }
                                        }
                                        gVar = this.f41995f;
                                        if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                            gVar.put(strB, Boolean.FALSE);
                                            num = (Integer) gVar2.get(strB);
                                            if (num != null) {
                                                numValueOf = Integer.valueOf(num.intValue() + 1);
                                            } else {
                                                numValueOf = null;
                                            }
                                            gVar2.put(strB, numValueOf);
                                            kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                            return true;
                                        }
                                    } else {
                                        gVar = this.f41995f;
                                        if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                                            gVar.put(strB, Boolean.FALSE);
                                            num = (Integer) gVar2.get(strB);
                                            if (num != null) {
                                                numValueOf = Integer.valueOf(num.intValue() + 1);
                                            } else {
                                                numValueOf = null;
                                            }
                                            gVar2.put(strB, numValueOf);
                                            kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        gVar = this.f41995f;
                        if (Intrinsics.e((Boolean) gVar.get(strB), Boolean.TRUE)) {
                            gVar.put(strB, Boolean.FALSE);
                            num = (Integer) gVar2.get(strB);
                            if (num != null) {
                                numValueOf = Integer.valueOf(num.intValue() + 1);
                            } else {
                                numValueOf = null;
                            }
                            gVar2.put(strB, numValueOf);
                            kotlinx.coroutines.n.w((d0) this.f41997h.getF87262a(), null, null, new HomeRevampBBAnimationHelper$updateCount$1(this, strB, null), 3);
                            return true;
                        }
                    }
                }
            } else {
                if (z) {
                    Lazy lazy = l.f30816a;
                    return l.e(sharedPreferences, str);
                }
                Lazy lazy2 = l.f30816a;
                if (!StringsKt.T(str)) {
                    if (x.x(str, "swiggy://", false)) {
                        strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(str, "toing://", false)) {
                        strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                    }
                    HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                    if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                        try {
                            int length = str.length();
                            int iQ = StringsKt.Q(str, ':', 0, 6);
                            int i2 = iQ + 2;
                            if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                                int i3 = iQ + 3;
                                int i4 = i3;
                                while (i4 < length) {
                                    char cCharAt = str.charAt(i4);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    }
                                    i4++;
                                }
                                strSubstring = str.substring(i3, i4);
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
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrlV != null) {
                        httpUrlV.encodedPath();
                    }
                    g gVar3 = l.b;
                    if (gVar3.get(strSubstring) == null) {
                        gVar3.put(strSubstring, Integer.valueOf(sharedPreferences.getInt(strSubstring, 0)));
                    }
                    Integer num3 = (Integer) gVar3.get(strSubstring);
                    return num3 != null && num3.intValue() < 4;
                }
            }
        }
        return false;
    }
}
