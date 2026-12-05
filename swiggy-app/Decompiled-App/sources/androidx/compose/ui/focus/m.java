package androidx.compose.ui.focus;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.l0;
import androidx.collection.w0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.y1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.d2;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.u f6963a;
    public final androidx.compose.ui.platform.u b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f6965d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.f0 f6967f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z f6969h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f6964c = new z(2, 14, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f6966e = new l(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0 f6968g = new l0(1);

    public m(androidx.compose.ui.platform.u uVar, androidx.compose.ui.platform.u uVar2) {
        this.f6963a = uVar;
        this.b = uVar2;
        this.f6965d = new h(this, uVar2);
    }

    public final void c(boolean z) {
        e(8, z, true);
    }

    public final boolean d(boolean z) {
        c1 c1Var;
        if (i() != null) {
            z zVarI = i();
            l(null);
            if (zVarI != null) {
                zVarI.b1(FocusStateImpl.Active, FocusStateImpl.Inactive);
                if (!zVarI.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.p pVar = zVarI.f7911a.f7914e;
                androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarI);
                while (f0VarJ != null) {
                    if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                        while (pVar != null) {
                            if ((pVar.f7912c & 1024) != 0) {
                                androidx.compose.ui.p pVarC = pVar;
                                androidx.compose.runtime.collection.c cVar = null;
                                while (pVarC != null) {
                                    if (pVarC instanceof z) {
                                        ((z) pVarC).b1(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                                    } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                        int i2 = 0;
                                        for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                            if ((pVar2.f7912c & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    pVarC = pVar2;
                                                } else {
                                                    if (cVar == null) {
                                                        cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC != null) {
                                                        cVar.b(pVarC);
                                                        pVarC = null;
                                                    }
                                                    cVar.b(pVar2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    pVarC = androidx.compose.ui.node.k.c(cVar);
                                }
                            }
                            pVar = pVar.f7914e;
                        }
                    }
                    f0VarJ = f0VarJ.v();
                    pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
                }
            }
        }
        return true;
    }

    public final boolean e(int i2, boolean z, boolean z2) {
        boolean z3 = true;
        if (z) {
            d(z);
        } else {
            int i3 = k.f6962a[c.c(this.f6964c, i2).ordinal()];
            if (i3 == 1 || i3 == 2 || i3 == 3) {
                z3 = false;
            } else {
                if (i3 != 4) {
                    androidx.work.impl.model.p.j();
                    return false;
                }
                d(z);
            }
        }
        if (z3 && z2) {
            f();
        }
        return z3;
    }

    public final void f() {
        androidx.compose.ui.platform.u uVar = this.f6963a;
        if (uVar.isFocused() || uVar.hasFocus()) {
            uVar.clearFocus();
        } else if (uVar.hasFocus()) {
            View viewFindFocus = uVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            uVar.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0159 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0169 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x016e  */
    /* JADX WARN: Code duplicated, block: B:316:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:323:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x005d A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0162 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x014b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[ADDED_TO_REGION, LOOP:12: B:39:0x007a->B:67:0x00c6, LOOP_START, PHI: r6
  0x007a: PHI (r6v29 androidx.compose.ui.p) = (r6v23 androidx.compose.ui.p), (r6v30 androidx.compose.ui.p) binds: [B:38:0x0078, B:67:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x008b A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00df A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0104 A[ADDED_TO_REGION, LOOP:16: B:85:0x0104->B:113:0x0150, LOOP_START, PHI: r12
  0x0104: PHI (r12v14 androidx.compose.ui.p) = (r12v8 androidx.compose.ui.p), (r12v15 androidx.compose.ui.p) binds: [B:84:0x0102, B:113:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0106 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0110 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x011b A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v25, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v29, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v30, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v34, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r6v39 */
    public final boolean g(KeyEvent keyEvent, Function0 function0) {
        androidx.compose.ui.p pVar;
        androidx.compose.ui.node.f0 f0VarJ;
        androidx.compose.ui.node.i iVar;
        androidx.compose.ui.node.i iVar2;
        androidx.compose.ui.p pVar2;
        c1 c1Var;
        androidx.compose.ui.p pVarC;
        androidx.compose.runtime.collection.c cVar;
        androidx.compose.ui.p pVar3;
        androidx.compose.ui.node.f0 f0VarJ2;
        androidx.compose.ui.node.i iVar3;
        androidx.compose.ui.node.i iVar4;
        c1 c1Var2;
        androidx.compose.runtime.collection.c cVar2;
        androidx.compose.ui.p pVarC2;
        int size;
        c1 c1Var3;
        boolean z;
        z zVar = this.f6964c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f6965d.f6961e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!m(keyEvent)) {
                Trace.endSection();
                return false;
            }
            z zVarA = t.a(zVar);
            if (zVarA != null) {
                if (!zVarA.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitLocalDescendants called on an unattached node");
                }
                androidx.compose.ui.p pVar4 = zVarA.f7911a;
                if ((pVar4.f7913d & 9216) != 0) {
                    pVar2 = null;
                    for (androidx.compose.ui.p pVar5 = pVar4.f7915f; pVar5 != null; pVar5 = pVar5.f7915f) {
                        int i2 = pVar5.f7912c;
                        if ((i2 & 9216) != 0) {
                            if ((i2 & 1024) != 0) {
                                break;
                            }
                            pVar2 = pVar5;
                        }
                    }
                } else {
                    pVar2 = null;
                }
                if (pVar2 == null) {
                    if (zVarA == null) {
                        if (!zVar.f7911a.n) {
                            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                        }
                        pVar = zVar.f7911a.f7914e;
                        f0VarJ = androidx.compose.ui.node.k.j(zVar);
                        loop15: while (true) {
                            if (f0VarJ != null) {
                                iVar = null;
                                break;
                            }
                            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 8192) != 0) {
                                while (pVar != null) {
                                    if ((pVar.f7912c & 8192) != 0) {
                                        pVarC = pVar;
                                        cVar = null;
                                        while (pVarC != null) {
                                            if (pVarC instanceof androidx.compose.ui.input.key.e) {
                                                iVar = pVarC;
                                                break loop15;
                                            }
                                            if ((pVarC.f7912c & 8192) == 0) {
                                            }
                                            pVarC = androidx.compose.ui.node.k.c(cVar);
                                        }
                                    }
                                    pVar = pVar.f7914e;
                                }
                            }
                            f0VarJ = f0VarJ.v();
                            if (f0VarJ != null) {
                            }
                        }
                        iVar2 = (androidx.compose.ui.input.key.e) iVar;
                        if (iVar2 != null) {
                            pVar2 = ((androidx.compose.ui.p) iVar2).f7911a;
                        } else {
                            pVar2 = null;
                        }
                    } else {
                        if (!zVarA.f7911a.n) {
                            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                        }
                        pVar3 = zVarA.f7911a;
                        f0VarJ2 = androidx.compose.ui.node.k.j(zVarA);
                        loop11: while (true) {
                            if (f0VarJ2 != null) {
                                iVar3 = null;
                                break;
                            }
                            if ((((androidx.compose.ui.p) f0VarJ2.G.f7783g).f7913d & 8192) != 0) {
                                while (pVar3 != null) {
                                    if ((pVar3.f7912c & 8192) != 0) {
                                        cVar2 = null;
                                        pVarC2 = pVar3;
                                        while (pVarC2 != null) {
                                            if (pVarC2 instanceof androidx.compose.ui.input.key.e) {
                                                iVar3 = pVarC2;
                                                break loop11;
                                            }
                                            if ((pVarC2.f7912c & 8192) == 0) {
                                            }
                                            pVarC2 = androidx.compose.ui.node.k.c(cVar2);
                                        }
                                    }
                                    pVar3 = pVar3.f7914e;
                                }
                            }
                            f0VarJ2 = f0VarJ2.v();
                            if (f0VarJ2 != null) {
                            }
                        }
                        iVar4 = (androidx.compose.ui.input.key.e) iVar3;
                        if (iVar4 != null) {
                            pVar2 = ((androidx.compose.ui.p) iVar4).f7911a;
                        } else {
                            if (!zVar.f7911a.n) {
                                androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                            }
                            pVar = zVar.f7911a.f7914e;
                            f0VarJ = androidx.compose.ui.node.k.j(zVar);
                            loop15: while (true) {
                                if (f0VarJ != null) {
                                    iVar = null;
                                    break;
                                }
                                if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 8192) != 0) {
                                    while (pVar != null) {
                                        if ((pVar.f7912c & 8192) != 0) {
                                            pVarC = pVar;
                                            cVar = null;
                                            while (pVarC != null) {
                                                if (pVarC instanceof androidx.compose.ui.input.key.e) {
                                                    iVar = pVarC;
                                                    break loop15;
                                                }
                                                if ((pVarC.f7912c & 8192) == 0) {
                                                }
                                                pVarC = androidx.compose.ui.node.k.c(cVar);
                                            }
                                        }
                                        pVar = pVar.f7914e;
                                    }
                                }
                                f0VarJ = f0VarJ.v();
                                if (f0VarJ != null) {
                                }
                            }
                            iVar2 = (androidx.compose.ui.input.key.e) iVar;
                            if (iVar2 != null) {
                                pVar2 = ((androidx.compose.ui.p) iVar2).f7911a;
                            } else {
                                pVar2 = null;
                            }
                        }
                    }
                }
            } else if (zVarA == null) {
                if (!zVar.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                pVar = zVar.f7911a.f7914e;
                f0VarJ = androidx.compose.ui.node.k.j(zVar);
                loop15: while (true) {
                    if (f0VarJ != null) {
                        iVar = null;
                        break;
                    }
                    if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 8192) != 0) {
                        while (pVar != null) {
                            if ((pVar.f7912c & 8192) != 0) {
                                pVarC = pVar;
                                cVar = null;
                                while (pVarC != null) {
                                    if (pVarC instanceof androidx.compose.ui.input.key.e) {
                                        iVar = pVarC;
                                        break loop15;
                                    }
                                    if ((pVarC.f7912c & 8192) == 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                        androidx.compose.ui.p pVar6 = ((androidx.compose.ui.node.j) pVarC).p;
                                        int i3 = 0;
                                        pVarC = pVarC;
                                        cVar = cVar;
                                        while (pVar6 != null) {
                                            if ((pVar6.f7912c & 8192) != 0) {
                                                i3++;
                                                cVar = cVar;
                                                if (i3 == 1) {
                                                    pVarC = pVar6;
                                                } else {
                                                    if (cVar == null) {
                                                        cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC != null) {
                                                        cVar.b(pVarC);
                                                        pVarC = null;
                                                    }
                                                    cVar.b(pVar6);
                                                }
                                            }
                                            pVar6 = pVar6.f7915f;
                                            pVarC = pVarC;
                                            cVar = cVar;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    pVarC = androidx.compose.ui.node.k.c(cVar);
                                }
                            }
                            pVar = pVar.f7914e;
                        }
                    }
                    f0VarJ = f0VarJ.v();
                    pVar = (f0VarJ != null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
                }
                iVar2 = (androidx.compose.ui.input.key.e) iVar;
                if (iVar2 != null) {
                    pVar2 = ((androidx.compose.ui.p) iVar2).f7911a;
                } else {
                    pVar2 = null;
                }
            } else {
                if (!zVarA.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                pVar3 = zVarA.f7911a;
                f0VarJ2 = androidx.compose.ui.node.k.j(zVarA);
                loop11: while (true) {
                    if (f0VarJ2 != null) {
                        iVar3 = null;
                        break;
                    }
                    if ((((androidx.compose.ui.p) f0VarJ2.G.f7783g).f7913d & 8192) != 0) {
                        while (pVar3 != null) {
                            if ((pVar3.f7912c & 8192) != 0) {
                                cVar2 = null;
                                pVarC2 = pVar3;
                                while (pVarC2 != null) {
                                    if (pVarC2 instanceof androidx.compose.ui.input.key.e) {
                                        iVar3 = pVarC2;
                                        break loop11;
                                    }
                                    if ((pVarC2.f7912c & 8192) == 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                        androidx.compose.ui.p pVar7 = ((androidx.compose.ui.node.j) pVarC2).p;
                                        int i4 = 0;
                                        pVarC2 = pVarC2;
                                        cVar2 = cVar2;
                                        while (pVar7 != null) {
                                            if ((pVar7.f7912c & 8192) != 0) {
                                                i4++;
                                                cVar2 = cVar2;
                                                if (i4 == 1) {
                                                    pVarC2 = pVar7;
                                                } else {
                                                    if (cVar2 == null) {
                                                        cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC2 != null) {
                                                        cVar2.b(pVarC2);
                                                        pVarC2 = null;
                                                    }
                                                    cVar2.b(pVar7);
                                                }
                                            }
                                            pVar7 = pVar7.f7915f;
                                            pVarC2 = pVarC2;
                                            cVar2 = cVar2;
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarC2 = androidx.compose.ui.node.k.c(cVar2);
                                }
                            }
                            pVar3 = pVar3.f7914e;
                        }
                    }
                    f0VarJ2 = f0VarJ2.v();
                    pVar3 = (f0VarJ2 != null || (c1Var2 = f0VarJ2.G) == null) ? null : (y1) c1Var2.f7782f;
                }
                iVar4 = (androidx.compose.ui.input.key.e) iVar3;
                if (iVar4 != null) {
                    pVar2 = ((androidx.compose.ui.p) iVar4).f7911a;
                } else {
                    if (!zVar.f7911a.n) {
                        androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                    }
                    pVar = zVar.f7911a.f7914e;
                    f0VarJ = androidx.compose.ui.node.k.j(zVar);
                    loop15: while (true) {
                        if (f0VarJ != null) {
                            iVar = null;
                            break;
                        }
                        if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 8192) != 0) {
                            while (pVar != null) {
                                if ((pVar.f7912c & 8192) != 0) {
                                    pVarC = pVar;
                                    cVar = null;
                                    while (pVarC != null) {
                                        if (pVarC instanceof androidx.compose.ui.input.key.e) {
                                            iVar = pVarC;
                                            break loop15;
                                        }
                                        if ((pVarC.f7912c & 8192) == 0) {
                                        }
                                        pVarC = androidx.compose.ui.node.k.c(cVar);
                                    }
                                }
                                pVar = pVar.f7914e;
                            }
                        }
                        f0VarJ = f0VarJ.v();
                        if (f0VarJ != null) {
                        }
                    }
                    iVar2 = (androidx.compose.ui.input.key.e) iVar;
                    if (iVar2 != null) {
                        pVar2 = ((androidx.compose.ui.p) iVar2).f7911a;
                    } else {
                        pVar2 = null;
                    }
                }
            }
            if (pVar2 != null) {
                if (!pVar2.f7911a.n) {
                    androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.p pVar8 = pVar2.f7911a.f7914e;
                androidx.compose.ui.node.f0 f0VarJ3 = androidx.compose.ui.node.k.j(pVar2);
                ArrayList arrayList = null;
                while (f0VarJ3 != null) {
                    if ((((androidx.compose.ui.p) f0VarJ3.G.f7783g).f7913d & 8192) != 0) {
                        while (pVar8 != null) {
                            if ((pVar8.f7912c & 8192) != 0) {
                                androidx.compose.ui.p pVarC3 = pVar8;
                                androidx.compose.runtime.collection.c cVar3 = null;
                                while (pVarC3 != null) {
                                    if (pVarC3 instanceof androidx.compose.ui.input.key.e) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(pVarC3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (pVarC3.f7912c & 8192) != 0 && (pVarC3 instanceof androidx.compose.ui.node.j)) {
                                        int i5 = 0;
                                        for (androidx.compose.ui.p pVar9 = ((androidx.compose.ui.node.j) pVarC3).p; pVar9 != null; pVar9 = pVar9.f7915f) {
                                            if ((pVar9.f7912c & 8192) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    pVarC3 = pVar9;
                                                } else {
                                                    if (cVar3 == null) {
                                                        cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                    }
                                                    if (pVarC3 != null) {
                                                        cVar3.b(pVarC3);
                                                        pVarC3 = null;
                                                    }
                                                    cVar3.b(pVar9);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    pVarC3 = androidx.compose.ui.node.k.c(cVar3);
                                }
                            }
                            pVar8 = pVar8.f7914e;
                        }
                    }
                    f0VarJ3 = f0VarJ3.v();
                    pVar8 = (f0VarJ3 == null || (c1Var3 = f0VarJ3.G) == null) ? null : (y1) c1Var3.f7782f;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i6 = size - 1;
                        if (((androidx.compose.ui.input.key.e) arrayList.get(size)).Y(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                        if (i6 < 0) {
                            break;
                        }
                        size = i6;
                    }
                }
                ?? C = pVar2.f7911a;
                ?? cVar4 = 0;
                while (C != 0) {
                    if (C instanceof androidx.compose.ui.input.key.e) {
                        if (((androidx.compose.ui.input.key.e) C).Y(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((C.f7912c & 8192) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                        androidx.compose.ui.p pVar10 = ((androidx.compose.ui.node.j) C).p;
                        int i7 = 0;
                        cVar4 = cVar4;
                        C = C;
                        while (pVar10 != null) {
                            if ((pVar10.f7912c & 8192) != 0) {
                                i7++;
                                cVar4 = cVar4;
                                if (i7 == 1) {
                                    C = pVar10;
                                } else {
                                    if (cVar4 == 0) {
                                        cVar4 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (C != 0) {
                                        cVar4.b(C);
                                        C = 0;
                                    }
                                    cVar4.b(pVar10);
                                }
                            }
                            pVar10 = pVar10.f7915f;
                            cVar4 = cVar4;
                            C = C;
                        }
                        if (i7 == 1) {
                        }
                    }
                    C = androidx.compose.ui.node.k.c(cVar4);
                }
                if (((Boolean) function0.invoke()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? C2 = pVar2.f7911a;
                ?? cVar5 = 0;
                while (C2 != 0) {
                    if (C2 instanceof androidx.compose.ui.input.key.e) {
                        if (((androidx.compose.ui.input.key.e) C2).g0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((C2.f7912c & 8192) != 0 && (C2 instanceof androidx.compose.ui.node.j)) {
                        androidx.compose.ui.p pVar11 = ((androidx.compose.ui.node.j) C2).p;
                        int i8 = 0;
                        C2 = C2;
                        cVar5 = cVar5;
                        while (pVar11 != null) {
                            if ((pVar11.f7912c & 8192) != 0) {
                                i8++;
                                cVar5 = cVar5;
                                if (i8 == 1) {
                                    C2 = pVar11;
                                } else {
                                    if (cVar5 == 0) {
                                        cVar5 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (C2 != 0) {
                                        cVar5.b(C2);
                                        C2 = 0;
                                    }
                                    cVar5.b(pVar11);
                                }
                            }
                            pVar11 = pVar11.f7915f;
                            C2 = C2;
                            cVar5 = cVar5;
                        }
                        if (i8 == 1) {
                        }
                    }
                    C2 = androidx.compose.ui.node.k.c(cVar5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        if (((androidx.compose.ui.input.key.e) arrayList.get(i9)).g0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean h(int i2, androidx.compose.ui.geometry.c cVar, Function1 function1) {
        z zVar;
        c1 c1Var;
        z zVar2 = this.f6964c;
        z zVarA = t.a(zVar2);
        int i3 = 4;
        androidx.compose.ui.platform.u uVar = this.b;
        boolean zBooleanValue = false;
        if (zVarA != null) {
            LayoutDirection layoutDirection = uVar.getLayoutDirection();
            p pVarC1 = zVarA.c1();
            r rVar = pVarC1.f6977h;
            r rVar2 = pVarC1.f6978i;
            if (i2 == 1) {
                rVar = pVarC1.b;
            } else if (i2 == 2) {
                rVar = pVarC1.f6972c;
            } else if (i2 == 5) {
                rVar = pVarC1.f6973d;
            } else if (i2 == 6) {
                rVar = pVarC1.f6974e;
            } else if (i2 == 3) {
                int i4 = b0.f6952a[layoutDirection.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    rVar = rVar2;
                }
                if (rVar == r.b) {
                    rVar = null;
                }
                if (rVar == null) {
                    rVar = pVarC1.f6975f;
                }
            } else if (i2 == 4) {
                int i5 = b0.f6952a[layoutDirection.ordinal()];
                if (i5 == 1) {
                    rVar = rVar2;
                } else if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (rVar == r.b) {
                    rVar = null;
                }
                if (rVar == null) {
                    rVar = pVarC1.f6976g;
                }
            } else {
                if (i2 != 7 && i2 != 8) {
                    defpackage.e.f("invalid FocusDirection");
                    return null;
                }
                a aVar = new a(i2);
                m mVar = (m) androidx.compose.ui.node.k.k(zVarA).getFocusOwner();
                z zVarI = mVar.i();
                if (i2 == 7) {
                    pVarC1.f6979j.invoke(aVar);
                } else {
                    pVarC1.f6980k.invoke(aVar);
                }
                rVar = aVar.b ? r.f6982c : zVarI != mVar.i() ? r.f6983d : r.b;
            }
            r rVar3 = r.f6982c;
            if (!Intrinsics.e(rVar, rVar3)) {
                if (Intrinsics.e(rVar, r.f6983d)) {
                    z zVarA2 = t.a(zVar2);
                    if (zVarA2 != null) {
                        return (Boolean) function1.invoke(zVarA2);
                    }
                } else {
                    r rVar4 = r.b;
                    if (!Intrinsics.e(rVar, rVar4)) {
                        if (rVar == rVar4) {
                            defpackage.e.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (rVar == rVar3) {
                            defpackage.e.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        androidx.compose.runtime.collection.c cVar2 = rVar.f6984a;
                        int i6 = cVar2.f6311c;
                        if (i6 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = cVar2.f6310a;
                            boolean z = false;
                            for (int i7 = 0; i7 < i6; i7++) {
                                androidx.compose.ui.node.i iVar = (u) objArr[i7];
                                if (!((androidx.compose.ui.p) iVar).f7911a.n) {
                                    androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
                                }
                                androidx.compose.runtime.collection.c cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                androidx.compose.ui.p pVar = ((androidx.compose.ui.p) iVar).f7911a;
                                androidx.compose.ui.p pVar2 = pVar.f7915f;
                                if (pVar2 == null) {
                                    androidx.compose.ui.node.k.a(cVar3, pVar);
                                } else {
                                    cVar3.b(pVar2);
                                }
                                while (true) {
                                    int i8 = cVar3.f6311c;
                                    if (i8 == 0) {
                                        break;
                                    }
                                    androidx.compose.ui.p pVarC = (androidx.compose.ui.p) cVar3.k(i8 - 1);
                                    if ((pVarC.f7913d & 1024) == 0) {
                                        androidx.compose.ui.node.k.a(cVar3, pVarC);
                                    } else {
                                        while (pVarC != null) {
                                            if ((pVarC.f7912c & 1024) != 0) {
                                                androidx.compose.runtime.collection.c cVar4 = null;
                                                while (pVarC != null) {
                                                    if (pVarC instanceof z) {
                                                        if (((Boolean) function1.invoke((z) pVarC)).booleanValue()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                                        int i9 = 0;
                                                        for (androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                                            if ((pVar3.f7912c & 1024) != 0) {
                                                                i9++;
                                                                if (i9 == 1) {
                                                                    pVarC = pVar3;
                                                                } else {
                                                                    if (cVar4 == null) {
                                                                        cVar4 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                                    }
                                                                    if (pVarC != null) {
                                                                        cVar4.b(pVarC);
                                                                        pVarC = null;
                                                                    }
                                                                    cVar4.b(pVar3);
                                                                }
                                                            }
                                                        }
                                                        if (i9 == 1) {
                                                        }
                                                    }
                                                    pVarC = androidx.compose.ui.node.k.c(cVar4);
                                                }
                                                break;
                                            }
                                            pVarC = pVarC.f7915f;
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        zVarA = null;
        LayoutDirection layoutDirection2 = uVar.getLayoutDirection();
        FocusOwnerImpl$focusSearch$1 focusOwnerImpl$focusSearch$1 = new FocusOwnerImpl$focusSearch$1(zVarA, this, function1);
        if (i2 == 1 || i2 == 2) {
            return Boolean.valueOf(e0.e(zVar2, i2, focusOwnerImpl$focusSearch$1));
        }
        if (i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6) {
            return h0.m(i2, zVar2, cVar, focusOwnerImpl$focusSearch$1);
        }
        if (i2 == 7) {
            int i10 = b0.f6952a[layoutDirection2.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                i3 = 3;
            }
            z zVarA3 = t.a(zVar2);
            if (zVarA3 != null) {
                return h0.m(i3, zVarA3, cVar, focusOwnerImpl$focusSearch$1);
            }
            return null;
        }
        if (i2 != 8) {
            d2.g(e.a(i2), "Focus search invoked with invalid FocusDirection ");
            return null;
        }
        z zVarA4 = t.a(zVar2);
        if (zVarA4 == null) {
            zVar = null;
            break;
        }
        if (!zVarA4.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar4 = zVarA4.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarA4);
        loop5: while (true) {
            if (f0VarJ == null) {
                zVar = null;
                break;
            }
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 1024) != 0) {
                while (pVar4 != null) {
                    if ((pVar4.f7912c & 1024) != 0) {
                        androidx.compose.ui.p pVarC2 = pVar4;
                        androidx.compose.runtime.collection.c cVar5 = null;
                        while (pVarC2 != null) {
                            if (pVarC2 instanceof z) {
                                z zVar3 = (z) pVarC2;
                                if (zVar3.c1().f6971a) {
                                    zVar = zVar3;
                                    break loop5;
                                }
                            } else if ((pVarC2.f7912c & 1024) != 0 && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                int i11 = 0;
                                for (androidx.compose.ui.p pVar5 = ((androidx.compose.ui.node.j) pVarC2).p; pVar5 != null; pVar5 = pVar5.f7915f) {
                                    if ((pVar5.f7912c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            pVarC2 = pVar5;
                                        } else {
                                            if (cVar5 == null) {
                                                cVar5 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC2 != null) {
                                                cVar5.b(pVarC2);
                                                pVarC2 = null;
                                            }
                                            cVar5.b(pVar5);
                                        }
                                    }
                                }
                                if (i11 != 1) {
                                    pVarC2 = androidx.compose.ui.node.k.c(cVar5);
                                }
                            }
                            pVarC2 = androidx.compose.ui.node.k.c(cVar5);
                        }
                    }
                    pVar4 = pVar4.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar4 = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        if (zVar != null && zVar != zVar2) {
            zBooleanValue = ((Boolean) focusOwnerImpl$focusSearch$1.invoke(zVar)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final z i() {
        z zVar = this.f6969h;
        if (zVar == null || !zVar.n) {
            return null;
        }
        return zVar;
    }

    public final boolean j(final int i2, boolean z) {
        z zVarI = i();
        androidx.compose.ui.platform.u uVar = this.f6963a;
        if (zVarI == null || !zVarI.o || !uVar.w(i2)) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = Boolean.FALSE;
            z zVarI2 = i();
            Boolean boolH = h(i2, uVar.getEmbeddedViewFocusRect(), new Function1<z, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Boolean boolValueOf = Boolean.valueOf(((z) obj).h1(i2));
                    ref$ObjectRef.f87429a = boolValueOf;
                    return boolValueOf;
                }
            });
            if (!Intrinsics.e(boolH, Boolean.TRUE) || zVarI2 == i()) {
                if (boolH != null && ref$ObjectRef.f87429a != null) {
                    if (!boolH.booleanValue() || !((Boolean) ref$ObjectRef.f87429a).booleanValue()) {
                        if (h0.g(i2) && z && e(i2, false, false)) {
                            Boolean boolH2 = h(i2, null, new Function1<z, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(((z) obj).h1(i2));
                                }
                            });
                            if (boolH2 != null ? boolH2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean k(final int i2) {
        if (!e(i2, false, false)) {
            return false;
        }
        Boolean boolH = h(i2, null, new Function1<z, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$resetFocus$successfulReset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((z) obj).h1(i2));
            }
        });
        boolean zBooleanValue = boolH != null ? boolH.booleanValue() : false;
        if (!zBooleanValue) {
            f();
        }
        return zBooleanValue;
    }

    public final void l(z zVar) {
        z zVar2 = this.f6969h;
        this.f6969h = zVar;
        l0 l0Var = this.f6968g;
        Object[] objArr = l0Var.f2162a;
        int i2 = l0Var.b;
        for (int i3 = 0; i3 < i2; i3++) {
            ((i) objArr[i3]).a(zVar2, zVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0203  */
    /* JADX WARN: Code duplicated, block: B:49:0x0220  */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX WARN: Code duplicated, block: B:52:0x026d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3, types: [int] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    public final boolean m(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        boolean z;
        long j2;
        int iNumberOfTrailingZeros2;
        long[] jArr;
        long[] jArr2;
        int i2;
        long[] jArr3;
        long[] jArr4;
        int i3;
        int i4;
        long[] jArr5;
        int i5;
        long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
        int iQ = in.swiggy.android.feature.fingerprint.e.Q(keyEvent);
        int i6 = -862048943;
        long j3 = 0;
        char c2 = '\b';
        int i7 = 0;
        boolean z2 = true;
        if (!in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(iQ, 2)) {
            if (!in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(iQ, 1)) {
                return true;
            }
            androidx.collection.f0 f0Var = this.f6967f;
            if (f0Var == null || !f0Var.a(jM)) {
                return false;
            }
            androidx.collection.f0 f0Var2 = this.f6967f;
            if (f0Var2 != null) {
                int iHashCode = Long.hashCode(jM) * (-862048943);
                int i8 = iHashCode ^ (iHashCode << 16);
                int i9 = i8 & 127;
                int i10 = f0Var2.f2127c;
                int i11 = i8 >>> 7;
                loop5: while (true) {
                    int i12 = i11 & i10;
                    long[] jArr6 = f0Var2.f2126a;
                    int i13 = i12 >> 3;
                    int i14 = (i12 & 7) << 3;
                    long j4 = ((jArr6[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr6[i13] >>> i14);
                    long j5 = (((long) i9) * 72340172838076673L) ^ j4;
                    for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i12) & i10;
                        if (f0Var2.b[iNumberOfTrailingZeros] == jM) {
                            break loop5;
                        }
                    }
                    if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i7 += 8;
                    i11 = i12 + i7;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    f0Var2.f2128d--;
                    long[] jArr7 = f0Var2.f2126a;
                    int i15 = f0Var2.f2127c;
                    int i16 = iNumberOfTrailingZeros >> 3;
                    int i17 = (iNumberOfTrailingZeros & 7) << 3;
                    long j7 = (jArr7[i16] & (~(255 << i17))) | (254 << i17);
                    jArr7[i16] = j7;
                    jArr7[(((iNumberOfTrailingZeros - 7) & i15) + (i15 & 7)) >> 3] = j7;
                    return true;
                }
            }
            return true;
        }
        androidx.collection.f0 f0Var3 = this.f6967f;
        if (f0Var3 == null) {
            f0Var3 = new androidx.collection.f0(3);
            this.f6967f = f0Var3;
        }
        androidx.collection.f0 f0Var4 = f0Var3;
        int iHashCode2 = Long.hashCode(jM) * (-862048943);
        int i18 = iHashCode2 ^ (iHashCode2 << 16);
        int i19 = i18 >>> 7;
        int i20 = i18 & 127;
        int i21 = f0Var4.f2127c;
        int i22 = i19 & i21;
        int i23 = 0;
        loop0: while (true) {
            long[] jArr8 = f0Var4.f2126a;
            int i24 = i22 >> 3;
            int i25 = (i22 & 7) << 3;
            long j8 = (jArr8[i24] >>> i25) | ((jArr8[i24 + 1] << (64 - i25)) & ((-i25) >> 63));
            int i26 = i6;
            long j9 = i20;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L);
            while (j11 != j3) {
                iNumberOfTrailingZeros2 = (i22 + (Long.numberOfTrailingZeros(j11) >> 3)) & i21;
                long j12 = j3;
                if (f0Var4.b[iNumberOfTrailingZeros2] == jM) {
                    z = true;
                    break loop0;
                }
                j11 &= j11 - 1;
                j3 = j12;
            }
            long j13 = j3;
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != j13) {
                int iB = f0Var4.b(i19);
                if (f0Var4.f2129e != 0 || ((f0Var4.f2126a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    z = true;
                    j2 = 128;
                } else {
                    int i27 = f0Var4.f2127c;
                    if (i27 > 8) {
                        long j14 = f0Var4.f2128d;
                        kotlin.u uVar = kotlin.v.b;
                        if (Long.compare((j14 * 32) ^ Long.MIN_VALUE, (((long) i27) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr9 = f0Var4.f2126a;
                            int i28 = f0Var4.f2127c;
                            long[] jArr10 = f0Var4.b;
                            int i29 = (i28 + 7) >> 3;
                            int i30 = 0;
                            while (i30 < i29) {
                                long j15 = jArr9[i30] & (-9187201950435737472L);
                                jArr9[i30] = ((~j15) + (j15 >>> 7)) & (-72340172838076674L);
                                i30++;
                                c2 = c2;
                                i28 = i28;
                            }
                            char c3 = c2;
                            int i31 = i28;
                            j2 = 128;
                            int iA = kotlin.collections.x.A(jArr9);
                            int i32 = iA - 1;
                            long j16 = 72057594037927935L;
                            jArr9[i32] = (jArr9[i32] & 72057594037927935L) | (-72057594037927936L);
                            jArr9[iA] = jArr9[0];
                            int i33 = i31;
                            int i34 = 0;
                            while (i34 != i33) {
                                int i35 = i34 >> 3;
                                int i36 = (i34 & 7) << 3;
                                long j17 = (jArr9[i35] >> i36) & 255;
                                if (j17 != 128 && j17 == 254) {
                                    int iHashCode3 = Long.hashCode(jArr10[i34]) * i26;
                                    int i37 = iHashCode3 ^ (iHashCode3 << 16);
                                    long j18 = j16;
                                    int i38 = i37 >>> 7;
                                    int iB2 = f0Var4.b(i38);
                                    int i39 = i38 & i33;
                                    char c4 = c3;
                                    if (((iB2 - i39) & i33) / 8 == ((i34 - i39) & i33) / 8) {
                                        jArr9[i35] = ((~(255 << i36)) & jArr9[i35]) | (((long) (i37 & 127)) << i36);
                                        jArr9[jArr9.length - 1] = (jArr9[0] & j18) | Long.MIN_VALUE;
                                        i34++;
                                    } else {
                                        int i40 = iB2 >> 3;
                                        long j19 = jArr9[i40];
                                        int i41 = (iB2 & 7) << 3;
                                        if (((j19 >> i41) & 255) == 128) {
                                            int i42 = i34;
                                            jArr9[i40] = (j19 & (~(255 << i41))) | (((long) (i37 & 127)) << i41);
                                            jArr9[i35] = (jArr9[i35] & (~(255 << i36))) | (128 << i36);
                                            jArr10[iB2] = jArr10[i42];
                                            jArr10[i42] = j13;
                                            i5 = i42;
                                        } else {
                                            int i43 = i34;
                                            jArr9[i40] = (j19 & (~(255 << i41))) | (((long) (i37 & 127)) << i41);
                                            long j20 = jArr10[iB2];
                                            jArr10[iB2] = jArr10[i43];
                                            jArr10[i43] = j20;
                                            i5 = i43 - 1;
                                        }
                                        jArr9[jArr9.length - 1] = (jArr9[0] & j18) | Long.MIN_VALUE;
                                        i34 = i5 + 1;
                                        i33 = i33;
                                    }
                                    j16 = j18;
                                    c3 = c4;
                                    z2 = z2;
                                } else {
                                    i34++;
                                }
                            }
                            z = z2;
                            f0Var4.f2129e = w0.a(f0Var4.f2127c) - f0Var4.f2128d;
                        } else {
                            z = true;
                            j2 = 128;
                            int iB3 = w0.b(f0Var4.f2127c);
                            jArr = f0Var4.f2126a;
                            jArr2 = f0Var4.b;
                            i2 = f0Var4.f2127c;
                            f0Var4.c(iB3);
                            jArr3 = f0Var4.f2126a;
                            jArr4 = f0Var4.b;
                            i3 = f0Var4.f2127c;
                            i4 = 0;
                            while (i4 < i2) {
                                if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                                    long j21 = jArr2[i4];
                                    int iHashCode4 = Long.hashCode(j21) * i26;
                                    int i44 = iHashCode4 ^ (iHashCode4 << 16);
                                    jArr5 = jArr3;
                                    int iB4 = f0Var4.b(i44 >>> 7);
                                    long j22 = i44 & 127;
                                    int i45 = iB4 >> 3;
                                    int i46 = (iB4 & 7) << 3;
                                    long j23 = (jArr5[i45] & (~(255 << i46))) | (j22 << i46);
                                    jArr5[i45] = j23;
                                    jArr5[(((iB4 - 7) & i3) + (i3 & 7)) >> 3] = j23;
                                    jArr4[iB4] = j21;
                                } else {
                                    jArr5 = jArr3;
                                }
                                i4++;
                                jArr3 = jArr5;
                                jArr = jArr;
                                jArr2 = jArr2;
                            }
                        }
                    } else {
                        z = true;
                        j2 = 128;
                        int iB5 = w0.b(f0Var4.f2127c);
                        jArr = f0Var4.f2126a;
                        jArr2 = f0Var4.b;
                        i2 = f0Var4.f2127c;
                        f0Var4.c(iB5);
                        jArr3 = f0Var4.f2126a;
                        jArr4 = f0Var4.b;
                        i3 = f0Var4.f2127c;
                        i4 = 0;
                        while (i4 < i2) {
                            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                                long j24 = jArr2[i4];
                                int iHashCode5 = Long.hashCode(j24) * i26;
                                int i47 = iHashCode5 ^ (iHashCode5 << 16);
                                jArr5 = jArr3;
                                int iB6 = f0Var4.b(i47 >>> 7);
                                long j25 = i47 & 127;
                                int i48 = iB6 >> 3;
                                int i49 = (iB6 & 7) << 3;
                                long j26 = (jArr5[i48] & (~(255 << i49))) | (j25 << i49);
                                jArr5[i48] = j26;
                                jArr5[(((iB6 - 7) & i3) + (i3 & 7)) >> 3] = j26;
                                jArr4[iB6] = j24;
                            } else {
                                jArr5 = jArr3;
                            }
                            i4++;
                            jArr3 = jArr5;
                            jArr = jArr;
                            jArr2 = jArr2;
                        }
                    }
                    iB = f0Var4.b(i19);
                }
                iNumberOfTrailingZeros2 = iB;
                f0Var4.f2128d++;
                int i50 = f0Var4.f2129e;
                long[] jArr11 = f0Var4.f2126a;
                int i51 = iNumberOfTrailingZeros2 >> 3;
                long j27 = jArr11[i51];
                int i52 = (iNumberOfTrailingZeros2 & 7) << 3;
                f0Var4.f2129e = i50 - (((j27 >> i52) & 255) == j2 ? z : 0);
                int i53 = f0Var4.f2127c;
                long j28 = (j27 & (~(255 << i52))) | (j9 << i52);
                jArr11[i51] = j28;
                jArr11[(((iNumberOfTrailingZeros2 - 7) & i53) + (i53 & 7)) >> 3] = j28;
                break;
            }
            i23 += 8;
            i22 = (i22 + i23) & i21;
            i6 = i26;
            j3 = j13;
        }
        f0Var4.b[iNumberOfTrailingZeros2] = jM;
        return z;
    }
}
