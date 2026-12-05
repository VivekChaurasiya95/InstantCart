package in.swiggy.android.perfmetrics;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.r3;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f62129a = a0.j("surface_type", "screen_name", "compose_phase", "compose_scroll_direction");

    /* JADX WARN: Code duplicated, block: B:103:0x016b  */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:106:0x017a  */
    /* JADX WARN: Code duplicated, block: B:108:0x017d  */
    /* JADX WARN: Code duplicated, block: B:112:0x018e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0190  */
    /* JADX WARN: Code duplicated, block: B:116:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x019f  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:141:0x0224 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:0x0237  */
    /* JADX WARN: Code duplicated, block: B:148:0x0241  */
    /* JADX WARN: Code duplicated, block: B:150:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce A[LOOP:0: B:61:0x00c2->B:66:0x00ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x0119  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0129  */
    /* JADX WARN: Code duplicated, block: B:85:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b  */
    /* JADX WARN: Code duplicated, block: B:96:0x014e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX WARN: Code duplicated, block: B:99:0x0158  */
    public static final void a(String str, Map map, String str2, String str3, Map map2, m mVar, int i2, int i3) {
        int i4;
        String str4;
        int i5;
        Map mapC;
        int i6;
        int i7;
        boolean z;
        Map map3;
        y1 y1VarW;
        View view;
        boolean zG;
        Object objU;
        Context context;
        Activity activity;
        boolean zG2;
        Object objU2;
        Object obj;
        String str5;
        Map mapC2;
        Object obj2;
        String str6;
        Map mapC3;
        Map mapA;
        Map mapC4;
        Map map4;
        int i8;
        boolean z2;
        boolean zG3;
        Object objU3;
        in.swiggy.android.perfkit.jankstats.d dVar;
        boolean zI;
        Object objU4;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objU5;
        in.swiggy.android.perfkit.jankstats.d dVar2;
        boolean zI2;
        Object objU6;
        str.getClass();
        map.getClass();
        str2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(986476894);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(map) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(str2) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                str4 = str3;
                i4 |= i0Var.g(str4) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    mapC = map2;
                    if (i0Var.i(mapC)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i4;
                if ((i7 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i7 & 1, z)) {
                    if (i9 != 0) {
                        str4 = "idle";
                    }
                    if (i5 != 0) {
                        mapC = p0.c();
                    }
                    view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                    zG = i0Var.g(view);
                    objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        context = view.getContext();
                        context.getClass();
                        while (true) {
                            if (!(context instanceof Activity)) {
                                if (!(context instanceof ContextWrapper)) {
                                    objU = null;
                                    break;
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                    context.getClass();
                                }
                            } else {
                                objU = (Activity) context;
                                break;
                            }
                        }
                        i0Var.t0(objU);
                    }
                    activity = (Activity) objU;
                    zG2 = i0Var.g(map) | i0Var.g(mapC);
                    objU2 = i0Var.U();
                    if (zG2 || objU2 == w0Var) {
                        LinkedHashMap linkedHashMapK = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                        obj = map.get("collection_id");
                        if (obj instanceof String) {
                            str5 = (String) obj;
                        } else {
                            str5 = null;
                        }
                        if (str5 == null) {
                            mapC2 = null;
                        } else {
                            if (StringsKt.T(str5)) {
                                str5 = null;
                            }
                            if (str5 != null) {
                                mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                            } else {
                                mapC2 = null;
                            }
                        }
                        if (mapC2 == null) {
                            mapC2 = p0.c();
                        }
                        LinkedHashMap linkedHashMapK2 = p0.k(linkedHashMapK, mapC2);
                        obj2 = map.get("deep_link");
                        if (obj2 instanceof String) {
                            str6 = (String) obj2;
                        } else {
                            str6 = null;
                        }
                        if (str6 == null) {
                            mapC3 = null;
                        } else {
                            if (StringsKt.T(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                            } else {
                                mapC3 = null;
                            }
                        }
                        if (mapC3 == null) {
                            mapC3 = p0.c();
                        }
                        LinkedHashMap linkedHashMapK3 = p0.k(linkedHashMapK2, mapC3);
                        mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                        if (mapA.isEmpty()) {
                            mapA = null;
                        }
                        if (mapA != null) {
                            mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                        } else {
                            mapC4 = null;
                        }
                        if (mapC4 == null) {
                            mapC4 = p0.c();
                        }
                        objU2 = p0.k(linkedHashMapK3, mapC4);
                        i0Var.t0(objU2);
                    }
                    map4 = (Map) objU2;
                    i8 = i7 & 14;
                    if (i8 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zG3 = z2 | i0Var.g(map4);
                    objU3 = i0Var.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                        i0Var.t0(objU3);
                    }
                    dVar = (in.swiggy.android.perfkit.jankstats.d) objU3;
                    zI = i0Var.i(activity) | i0Var.i(dVar);
                    objU4 = i0Var.U();
                    if (zI || objU4 == w0Var) {
                        objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.i(activity, dVar, (Function2) objU4, i0Var);
                    Object[] objArr = {activity, view, str, str2, str4, dVar};
                    boolean zI3 = i0Var.i(view);
                    if (i8 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z6 = zI3 | z3;
                    if ((i7 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z6 | z4 | ((i7 & 7168) == 2048);
                    objU5 = i0Var.U();
                    if (!z5 || objU5 == w0Var) {
                        dVar2 = dVar;
                        ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$1 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                        i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$1);
                        objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$1;
                    } else {
                        dVar2 = dVar;
                    }
                    androidx.compose.runtime.j.j(objArr, (Function2) objU5, i0Var);
                    zI2 = i0Var.i(activity) | i0Var.i(dVar2) | i0Var.i(view);
                    objU6 = i0Var.U();
                    if (zI2 || objU6 == w0Var) {
                        objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                        i0Var.t0(objU6);
                    }
                    androidx.compose.runtime.j.c(activity, view, dVar2, (Function1) objU6, i0Var);
                } else {
                    i0Var.c0();
                }
                map3 = mapC;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new r3(str, map, str2, str4, map3, i2, i3);
                }
            }
            i4 |= 24576;
            mapC = map2;
            i7 = i4;
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                if (i9 != 0) {
                    str4 = "idle";
                }
                if (i5 != 0) {
                    mapC = p0.c();
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                zG = i0Var.g(view);
                objU = i0Var.U();
                w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                if (zG) {
                    context = view.getContext();
                    context.getClass();
                    while (true) {
                        if (!(context instanceof Activity)) {
                            if (!(context instanceof ContextWrapper)) {
                                objU = null;
                                break;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                                context.getClass();
                            }
                        } else {
                            objU = (Activity) context;
                            break;
                        }
                    }
                    i0Var.t0(objU);
                } else {
                    context = view.getContext();
                    context.getClass();
                    while (true) {
                        if (!(context instanceof Activity)) {
                            if (!(context instanceof ContextWrapper)) {
                                objU = null;
                                break;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                                context.getClass();
                            }
                        } else {
                            objU = (Activity) context;
                            break;
                        }
                    }
                    i0Var.t0(objU);
                }
                activity = (Activity) objU;
                zG2 = i0Var.g(map) | i0Var.g(mapC);
                objU2 = i0Var.U();
                if (zG2) {
                    LinkedHashMap linkedHashMapK4 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                    obj = map.get("collection_id");
                    if (obj instanceof String) {
                        str5 = (String) obj;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        mapC2 = null;
                    } else {
                        if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                        } else {
                            mapC2 = null;
                        }
                    }
                    if (mapC2 == null) {
                        mapC2 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK5 = p0.k(linkedHashMapK4, mapC2);
                    obj2 = map.get("deep_link");
                    if (obj2 instanceof String) {
                        str6 = (String) obj2;
                    } else {
                        str6 = null;
                    }
                    if (str6 == null) {
                        mapC3 = null;
                    } else {
                        if (StringsKt.T(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                        } else {
                            mapC3 = null;
                        }
                    }
                    if (mapC3 == null) {
                        mapC3 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK6 = p0.k(linkedHashMapK5, mapC3);
                    mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                    if (mapA.isEmpty()) {
                        mapA = null;
                    }
                    if (mapA != null) {
                        mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                    } else {
                        mapC4 = null;
                    }
                    if (mapC4 == null) {
                        mapC4 = p0.c();
                    }
                    objU2 = p0.k(linkedHashMapK6, mapC4);
                    i0Var.t0(objU2);
                } else {
                    LinkedHashMap linkedHashMapK7 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                    obj = map.get("collection_id");
                    if (obj instanceof String) {
                        str5 = (String) obj;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        mapC2 = null;
                    } else {
                        if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                        } else {
                            mapC2 = null;
                        }
                    }
                    if (mapC2 == null) {
                        mapC2 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK8 = p0.k(linkedHashMapK7, mapC2);
                    obj2 = map.get("deep_link");
                    if (obj2 instanceof String) {
                        str6 = (String) obj2;
                    } else {
                        str6 = null;
                    }
                    if (str6 == null) {
                        mapC3 = null;
                    } else {
                        if (StringsKt.T(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                        } else {
                            mapC3 = null;
                        }
                    }
                    if (mapC3 == null) {
                        mapC3 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK9 = p0.k(linkedHashMapK8, mapC3);
                    mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                    if (mapA.isEmpty()) {
                        mapA = null;
                    }
                    if (mapA != null) {
                        mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                    } else {
                        mapC4 = null;
                    }
                    if (mapC4 == null) {
                        mapC4 = p0.c();
                    }
                    objU2 = p0.k(linkedHashMapK9, mapC4);
                    i0Var.t0(objU2);
                }
                map4 = (Map) objU2;
                i8 = i7 & 14;
                if (i8 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zG3 = z2 | i0Var.g(map4);
                objU3 = i0Var.U();
                if (zG3) {
                    objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                    i0Var.t0(objU3);
                } else {
                    objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                    i0Var.t0(objU3);
                }
                dVar = (in.swiggy.android.perfkit.jankstats.d) objU3;
                zI = i0Var.i(activity) | i0Var.i(dVar);
                objU4 = i0Var.U();
                if (zI) {
                    objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.i(activity, dVar, (Function2) objU4, i0Var);
                Object[] objArr2 = {activity, view, str, str2, str4, dVar};
                boolean zI4 = i0Var.i(view);
                if (i8 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = zI4 | z3;
                if ((i7 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z7 | z4 | ((i7 & 7168) == 2048);
                objU5 = i0Var.U();
                if (z5) {
                    dVar2 = dVar;
                    ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$2 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                    i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$2);
                    objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$2;
                } else {
                    dVar2 = dVar;
                    ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$3 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                    i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$3);
                    objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$3;
                }
                androidx.compose.runtime.j.j(objArr2, (Function2) objU5, i0Var);
                zI2 = i0Var.i(activity) | i0Var.i(dVar2) | i0Var.i(view);
                objU6 = i0Var.U();
                if (zI2) {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                    i0Var.t0(objU6);
                }
                androidx.compose.runtime.j.c(activity, view, dVar2, (Function1) objU6, i0Var);
            } else {
                i0Var.c0();
            }
            map3 = mapC;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r3(str, map, str2, str4, map3, i2, i3);
            }
        }
        i4 |= 3072;
        str4 = str3;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                mapC = map2;
                if (i0Var.i(mapC)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i4;
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                if (i9 != 0) {
                    str4 = "idle";
                }
                if (i5 != 0) {
                    mapC = p0.c();
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                zG = i0Var.g(view);
                objU = i0Var.U();
                w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                if (zG) {
                    context = view.getContext();
                    context.getClass();
                    while (true) {
                        if (!(context instanceof Activity)) {
                            if (!(context instanceof ContextWrapper)) {
                                objU = null;
                                break;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                                context.getClass();
                            }
                        } else {
                            objU = (Activity) context;
                            break;
                        }
                    }
                    i0Var.t0(objU);
                } else {
                    context = view.getContext();
                    context.getClass();
                    while (true) {
                        if (!(context instanceof Activity)) {
                            if (!(context instanceof ContextWrapper)) {
                                objU = null;
                                break;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                                context.getClass();
                            }
                        } else {
                            objU = (Activity) context;
                            break;
                        }
                    }
                    i0Var.t0(objU);
                }
                activity = (Activity) objU;
                zG2 = i0Var.g(map) | i0Var.g(mapC);
                objU2 = i0Var.U();
                if (zG2) {
                    LinkedHashMap linkedHashMapK10 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                    obj = map.get("collection_id");
                    if (obj instanceof String) {
                        str5 = (String) obj;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        mapC2 = null;
                    } else {
                        if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                        } else {
                            mapC2 = null;
                        }
                    }
                    if (mapC2 == null) {
                        mapC2 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK11 = p0.k(linkedHashMapK10, mapC2);
                    obj2 = map.get("deep_link");
                    if (obj2 instanceof String) {
                        str6 = (String) obj2;
                    } else {
                        str6 = null;
                    }
                    if (str6 == null) {
                        mapC3 = null;
                    } else {
                        if (StringsKt.T(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                        } else {
                            mapC3 = null;
                        }
                    }
                    if (mapC3 == null) {
                        mapC3 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK12 = p0.k(linkedHashMapK11, mapC3);
                    mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                    if (mapA.isEmpty()) {
                        mapA = null;
                    }
                    if (mapA != null) {
                        mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                    } else {
                        mapC4 = null;
                    }
                    if (mapC4 == null) {
                        mapC4 = p0.c();
                    }
                    objU2 = p0.k(linkedHashMapK12, mapC4);
                    i0Var.t0(objU2);
                } else {
                    LinkedHashMap linkedHashMapK13 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                    obj = map.get("collection_id");
                    if (obj instanceof String) {
                        str5 = (String) obj;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        mapC2 = null;
                    } else {
                        if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                        } else {
                            mapC2 = null;
                        }
                    }
                    if (mapC2 == null) {
                        mapC2 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK14 = p0.k(linkedHashMapK13, mapC2);
                    obj2 = map.get("deep_link");
                    if (obj2 instanceof String) {
                        str6 = (String) obj2;
                    } else {
                        str6 = null;
                    }
                    if (str6 == null) {
                        mapC3 = null;
                    } else {
                        if (StringsKt.T(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                        } else {
                            mapC3 = null;
                        }
                    }
                    if (mapC3 == null) {
                        mapC3 = p0.c();
                    }
                    LinkedHashMap linkedHashMapK15 = p0.k(linkedHashMapK14, mapC3);
                    mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                    if (mapA.isEmpty()) {
                        mapA = null;
                    }
                    if (mapA != null) {
                        mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                    } else {
                        mapC4 = null;
                    }
                    if (mapC4 == null) {
                        mapC4 = p0.c();
                    }
                    objU2 = p0.k(linkedHashMapK15, mapC4);
                    i0Var.t0(objU2);
                }
                map4 = (Map) objU2;
                i8 = i7 & 14;
                if (i8 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zG3 = z2 | i0Var.g(map4);
                objU3 = i0Var.U();
                if (zG3) {
                    objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                    i0Var.t0(objU3);
                } else {
                    objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                    i0Var.t0(objU3);
                }
                dVar = (in.swiggy.android.perfkit.jankstats.d) objU3;
                zI = i0Var.i(activity) | i0Var.i(dVar);
                objU4 = i0Var.U();
                if (zI) {
                    objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.i(activity, dVar, (Function2) objU4, i0Var);
                Object[] objArr3 = {activity, view, str, str2, str4, dVar};
                boolean zI5 = i0Var.i(view);
                if (i8 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = zI5 | z3;
                if ((i7 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z8 | z4 | ((i7 & 7168) == 2048);
                objU5 = i0Var.U();
                if (z5) {
                    dVar2 = dVar;
                    ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                    i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$4);
                    objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$4;
                } else {
                    dVar2 = dVar;
                    ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$5 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                    i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$5);
                    objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$5;
                }
                androidx.compose.runtime.j.j(objArr3, (Function2) objU5, i0Var);
                zI2 = i0Var.i(activity) | i0Var.i(dVar2) | i0Var.i(view);
                objU6 = i0Var.U();
                if (zI2) {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                    i0Var.t0(objU6);
                }
                androidx.compose.runtime.j.c(activity, view, dVar2, (Function1) objU6, i0Var);
            } else {
                i0Var.c0();
            }
            map3 = mapC;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r3(str, map, str2, str4, map3, i2, i3);
            }
        }
        i4 |= 24576;
        mapC = map2;
        i7 = i4;
        if ((i7 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i7 & 1, z)) {
            if (i9 != 0) {
                str4 = "idle";
            }
            if (i5 != 0) {
                mapC = p0.c();
            }
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            zG = i0Var.g(view);
            objU = i0Var.U();
            w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            if (zG) {
                context = view.getContext();
                context.getClass();
                while (true) {
                    if (!(context instanceof Activity)) {
                        if (!(context instanceof ContextWrapper)) {
                            objU = null;
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                            context.getClass();
                        }
                    } else {
                        objU = (Activity) context;
                        break;
                    }
                }
                i0Var.t0(objU);
            } else {
                context = view.getContext();
                context.getClass();
                while (true) {
                    if (!(context instanceof Activity)) {
                        if (!(context instanceof ContextWrapper)) {
                            objU = null;
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                            context.getClass();
                        }
                    } else {
                        objU = (Activity) context;
                        break;
                    }
                }
                i0Var.t0(objU);
            }
            activity = (Activity) objU;
            zG2 = i0Var.g(map) | i0Var.g(mapC);
            objU2 = i0Var.U();
            if (zG2) {
                LinkedHashMap linkedHashMapK16 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                obj = map.get("collection_id");
                if (obj instanceof String) {
                    str5 = (String) obj;
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    mapC2 = null;
                } else {
                    if (StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                    } else {
                        mapC2 = null;
                    }
                }
                if (mapC2 == null) {
                    mapC2 = p0.c();
                }
                LinkedHashMap linkedHashMapK17 = p0.k(linkedHashMapK16, mapC2);
                obj2 = map.get("deep_link");
                if (obj2 instanceof String) {
                    str6 = (String) obj2;
                } else {
                    str6 = null;
                }
                if (str6 == null) {
                    mapC3 = null;
                } else {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                    } else {
                        mapC3 = null;
                    }
                }
                if (mapC3 == null) {
                    mapC3 = p0.c();
                }
                LinkedHashMap linkedHashMapK18 = p0.k(linkedHashMapK17, mapC3);
                mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                if (mapA.isEmpty()) {
                    mapA = null;
                }
                if (mapA != null) {
                    mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                } else {
                    mapC4 = null;
                }
                if (mapC4 == null) {
                    mapC4 = p0.c();
                }
                objU2 = p0.k(linkedHashMapK18, mapC4);
                i0Var.t0(objU2);
            } else {
                LinkedHashMap linkedHashMapK19 = p0.k(map, o0.b(new Pair("surface_type", "compose")));
                obj = map.get("collection_id");
                if (obj instanceof String) {
                    str5 = (String) obj;
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    mapC2 = null;
                } else {
                    if (StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        mapC2 = androidx.compose.ui.unit.a.q("screen_instance_key", "compose_collection:".concat(str5));
                    } else {
                        mapC2 = null;
                    }
                }
                if (mapC2 == null) {
                    mapC2 = p0.c();
                }
                LinkedHashMap linkedHashMapK110 = p0.k(linkedHashMapK19, mapC2);
                obj2 = map.get("deep_link");
                if (obj2 instanceof String) {
                    str6 = (String) obj2;
                } else {
                    str6 = null;
                }
                if (str6 == null) {
                    mapC3 = null;
                } else {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        mapC3 = androidx.compose.ui.unit.a.q("repro_deeplink", str6);
                    } else {
                        mapC3 = null;
                    }
                }
                if (mapC3 == null) {
                    mapC3 = p0.c();
                }
                LinkedHashMap linkedHashMapK111 = p0.k(linkedHashMapK110, mapC3);
                mapA = in.swiggy.android.perfkit.jankstats.j.a(mapC);
                if (mapA.isEmpty()) {
                    mapA = null;
                }
                if (mapA != null) {
                    mapC4 = o0.b(new Pair("jank_screen_attributes", mapA));
                } else {
                    mapC4 = null;
                }
                if (mapC4 == null) {
                    mapC4 = p0.c();
                }
                objU2 = p0.k(linkedHashMapK111, mapC4);
                i0Var.t0(objU2);
            }
            map4 = (Map) objU2;
            i8 = i7 & 14;
            if (i8 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zG3 = z2 | i0Var.g(map4);
            objU3 = i0Var.U();
            if (zG3) {
                objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                i0Var.t0(objU3);
            } else {
                objU3 = new in.swiggy.android.perfkit.jankstats.d(str, "compose_route", map4);
                i0Var.t0(objU3);
            }
            dVar = (in.swiggy.android.perfkit.jankstats.d) objU3;
            zI = i0Var.i(activity) | i0Var.i(dVar);
            objU4 = i0Var.U();
            if (zI) {
                objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                i0Var.t0(objU4);
            } else {
                objU4 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(activity, dVar, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.i(activity, dVar, (Function2) objU4, i0Var);
            Object[] objArr4 = {activity, view, str, str2, str4, dVar};
            boolean zI6 = i0Var.i(view);
            if (i8 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z9 = zI6 | z3;
            if ((i7 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z9 | z4 | ((i7 & 7168) == 2048);
            objU5 = i0Var.U();
            if (z5) {
                dVar2 = dVar;
                ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$6 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$6);
                objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$6;
            } else {
                dVar2 = dVar;
                ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 composeJankStatsTrackerKt$TrackComposeJankStats$2$7 = new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(view, str, str2, str4, null);
                i0Var.t0(composeJankStatsTrackerKt$TrackComposeJankStats$2$7);
                objU5 = composeJankStatsTrackerKt$TrackComposeJankStats$2$7;
            }
            androidx.compose.runtime.j.j(objArr4, (Function2) objU5, i0Var);
            zI2 = i0Var.i(activity) | i0Var.i(dVar2) | i0Var.i(view);
            objU6 = i0Var.U();
            if (zI2) {
                objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                i0Var.t0(objU6);
            } else {
                objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(15, activity, view, dVar2);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.c(activity, view, dVar2, (Function1) objU6, i0Var);
        } else {
            i0Var.c0();
        }
        map3 = mapC;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(str, map, str2, str4, map3, i2, i3);
        }
    }
}
