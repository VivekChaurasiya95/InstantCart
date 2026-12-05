package in.swiggy.android.header_widget.analytics;

import androidx.work.impl.model.p;
import com.google.android.gms.ads.y;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.o0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f51754a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f51755c;

    public b(in.swiggy.android.analytics.interfaces.a aVar, p0 p0Var, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        aVar.getClass();
        p0Var.getClass();
        bVar.getClass();
        this.f51754a = aVar;
        this.b = p0Var;
        this.f51755c = bVar;
    }

    public static void a(b bVar, String str, String str2, Map map, int i2) {
        if ((i2 & 8) != 0) {
            map = kotlin.collections.p0.c();
        }
        bVar.f51754a.d(bVar.f51754a.s(str, str2, "-", 0, "-", map));
    }

    public static /* synthetic */ void c(b bVar, String str, String str2, Map map, int i2) {
        if ((i2 & 8) != 0) {
            map = kotlin.collections.p0.c();
        }
        bVar.b(str, str2, "-", map);
    }

    public static MapBuilder d(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.b bVar, boolean z) {
        String lowerCase;
        String strName;
        MapBuilder mapBuilder = new MapBuilder();
        AnimationSequence animationSequenceB = dVar.b();
        if (animationSequenceB == null || (strName = animationSequenceB.name()) == null) {
            lowerCase = "-";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        mapBuilder.put("sequence_type", lowerCase);
        if (z) {
            String str = (String) CollectionsKt.firstOrNull(bVar.b());
            mapBuilder.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str != null ? str : "-");
        }
        return mapBuilder.b();
    }

    public static String e(in.swiggy.android.tejas.feature.header.model.d dVar) {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoD;
        FrequencyCappingInfo frequencyCappingInfo;
        String entityId;
        if (dVar == null || (periodicFrequencyCappingInfoD = dVar.d()) == null || (frequencyCappingInfo = periodicFrequencyCappingInfoD.getFrequencyCappingInfo()) == null || (entityId = frequencyCappingInfo.getEntityId()) == null) {
            return "-";
        }
        if (entityId.length() <= 0) {
            entityId = null;
        }
        return entityId != null ? entityId : "-";
    }

    public static Map f(in.swiggy.android.tejas.feature.header.model.g gVar, AnimationSequence animationSequence) {
        String lowerCase;
        String strName;
        if (animationSequence == null || (strName = animationSequence.name()) == null) {
            lowerCase = "-";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        Pair pair = new Pair("sequence_type", lowerCase);
        String strE = gVar.e();
        if (strE.length() <= 0) {
            strE = null;
        }
        return kotlin.collections.p0.g(pair, new Pair("surge_type", strE != null ? strE : "-"));
    }

    public final void b(String str, String str2, String str3, Map map) {
        this.f51754a.a(this.f51754a.s(str, str2, str3, 0, "-", map));
    }

    public final void g(y yVar) {
        String str;
        String str2;
        BusinessLine businessLine = (BusinessLine) this.b.getValue();
        if (businessLine != null) {
            switch (a.b[businessLine.ordinal()]) {
                case 1:
                    str = "food-page";
                    break;
                case 2:
                    str = "store-menu-instamart";
                    break;
                case 3:
                    str = "DO-Home";
                    break;
                case 4:
                    str = "Do-Event-Home";
                    break;
                case 5:
                    str = "gifting-hp";
                    break;
                case 6:
                case 7:
                case 8:
                    str = "-";
                    break;
                default:
                    p.j();
                    return;
            }
        } else {
            str = null;
        }
        if (str == null) {
            w.o("GlobalPmmAnalytics", "screenName unavailable");
            str2 = null;
        } else {
            str2 = str;
        }
        if (str2 == null) {
            return;
        }
        boolean z = yVar instanceof g;
        in.swiggy.android.analytics.interfaces.a aVar = this.f51754a;
        if (z) {
            g gVar = (g) yVar;
            in.swiggy.android.tejas.feature.header.model.b bVar = gVar.f51762e;
            in.swiggy.android.tejas.feature.header.model.d dVar = gVar.f51761d;
            int i2 = a.f51753a[gVar.f51763f.ordinal()];
            if (i2 == 1) {
                b(str2, "impression-global-pmm-logo", e(dVar), d(dVar, bVar, false));
                return;
            } else if (i2 == 2) {
                aVar.d(this.f51754a.s(str2, "click-global-pmm-logo", e(dVar), 0, "-", d(dVar, bVar, false)));
                return;
            } else {
                p.j();
                return;
            }
        }
        if (yVar instanceof f) {
            f fVar = (f) yVar;
            in.swiggy.android.tejas.feature.header.model.b bVar2 = fVar.f51759e;
            in.swiggy.android.tejas.feature.header.model.d dVar2 = fVar.f51758d;
            int i3 = a.f51753a[fVar.f51760f.ordinal()];
            if (i3 == 1) {
                b(str2, "impression-global-pmm-elongated", e(dVar2), d(dVar2, bVar2, true));
                return;
            } else if (i3 == 2) {
                aVar.d(this.f51754a.s(str2, "click-global-pmm-elongated", e(dVar2), 0, "-", d(dVar2, bVar2, true)));
                return;
            } else {
                p.j();
                return;
            }
        }
        if (yVar instanceof h) {
            h hVar = (h) yVar;
            in.swiggy.android.tejas.feature.header.model.d dVar3 = hVar.f51764d;
            int i4 = a.f51753a[hVar.f51765e.ordinal()];
            if (i4 == 1) {
                String strE = e(dVar3);
                String lowerCase = dVar3.b().name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                b(str2, "impression-global-pmm-story", strE, o0.b(new Pair("sequence_type", lowerCase)));
                return;
            }
            if (i4 != 2) {
                p.j();
                return;
            }
            String str3 = hVar.f51766f ? "click-global-pmm-story-close" : "click-global-pmm-story";
            String strE2 = e(dVar3);
            String lowerCase2 = dVar3.b().name().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            aVar.d(this.f51754a.s(str2, str3, strE2, 0, "-", o0.b(new Pair("sequence_type", lowerCase2))));
            return;
        }
        if (yVar instanceof e) {
            ArrayList arrayListH = ((in.swiggy.android.discovery.datamanager.c) this.f51755c).h();
            b(str2, "impression-global-pmm-default-header", "-", androidx.compose.ui.unit.a.q(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, (arrayListH != null ? arrayListH.size() : 0) <= 1 ? "single BU" : "default"));
            return;
        }
        if (yVar instanceof c) {
            int i5 = a.f51753a[((c) yVar).f51756d.ordinal()];
            if (i5 == 1) {
                c(this, str2, "impression-global-pmm-account", null, 12);
                return;
            } else if (i5 == 2) {
                a(this, str2, "click-global-pmm-account", null, 12);
                return;
            } else {
                p.j();
                return;
            }
        }
        if (yVar instanceof d) {
            int i6 = a.f51753a[((d) yVar).f51757d.ordinal()];
            if (i6 == 1) {
                c(this, str2, "impression-global-pmm-address", null, 12);
                return;
            } else if (i6 == 2) {
                a(this, str2, "click-global-pmm-address", null, 12);
                return;
            } else {
                p.j();
                return;
            }
        }
        if (!(yVar instanceof i)) {
            p.j();
            return;
        }
        i iVar = (i) yVar;
        AnimationSequence animationSequence = iVar.f51768e;
        in.swiggy.android.tejas.feature.header.model.g gVar2 = iVar.f51767d;
        int i7 = a.f51753a[iVar.f51769f.ordinal()];
        if (i7 == 1) {
            c(this, str2, "impression-global-surge", f(gVar2, animationSequence), 4);
        } else if (i7 == 2) {
            a(this, str2, "click", f(gVar2, animationSequence), 4);
        } else {
            p.j();
        }
    }
}
