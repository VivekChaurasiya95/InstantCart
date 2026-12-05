package in.swiggy.android.food.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z {
    public static final SparseIntArray I;
    public final androidx.compose.runtime.internal.b A;
    public final androidx.compose.runtime.internal.b B;
    public final androidx.compose.runtime.internal.b C;
    public final androidx.compose.runtime.internal.b D;
    public final androidx.compose.runtime.internal.b E;
    public y F;
    public Boolean G;
    public long H;
    public final SwiggySwipeRefreshLayout w;
    public final androidx.compose.runtime.internal.b x;
    public final FrameLayout y;
    public final SwiggyCommonRecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.include_food_error_layout, 4);
        sparseIntArray.put(in.swiggy.android.food.d.include_pathway_unavailable_layout, 5);
        sparseIntArray.put(in.swiggy.android.food.d.include_gourmet_pathway_unavailable_layout, 6);
        sparseIntArray.put(in.swiggy.android.food.d.gourmet_error_layout, 7);
        sparseIntArray.put(in.swiggy.android.food.d.include_toing_error_layout, 8);
        sparseIntArray.put(in.swiggy.android.food.d.filter_suggestions_overlay_stub, 9);
    }

    public l(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 10, null, I);
        SwiggySwipeRefreshLayout swiggySwipeRefreshLayout = (SwiggySwipeRefreshLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        super(30, view, gVar);
        this.w = swiggySwipeRefreshLayout;
        this.x = bVar;
        this.y = frameLayout;
        this.z = swiggyCommonRecyclerView;
        this.A = bVar2;
        this.B = bVar3;
        this.C = bVar4;
        this.D = bVar5;
        this.E = bVar6;
        this.H = -1L;
        swiggySwipeRefreshLayout.setTag(null);
        bVar.f6555e = this;
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        bVar5.f6555e = this;
        bVar6.f6555e = this;
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 536870912;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((y) obj);
            return true;
        }
        if (97 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.H |= 2147483648L;
        }
        c(97);
        C();
    }

    public final void a0(y yVar) {
        this.F = yVar;
        synchronized (this) {
            this.H |= FileUtils.ONE_GB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:110:0x0208  */
    /* JADX WARN: Code duplicated, block: B:111:0x020b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0218  */
    /* JADX WARN: Code duplicated, block: B:118:0x021d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0227  */
    /* JADX WARN: Code duplicated, block: B:122:0x022e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0236  */
    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:128:0x023b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x023d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0245  */
    /* JADX WARN: Code duplicated, block: B:134:0x024f  */
    /* JADX WARN: Code duplicated, block: B:136:0x025c  */
    /* JADX WARN: Code duplicated, block: B:139:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x026d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0278  */
    /* JADX WARN: Code duplicated, block: B:143:0x027e  */
    /* JADX WARN: Code duplicated, block: B:145:0x028e  */
    /* JADX WARN: Code duplicated, block: B:148:0x029f  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:154:0x02af  */
    /* JADX WARN: Code duplicated, block: B:157:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:175:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0302  */
    /* JADX WARN: Code duplicated, block: B:178:0x0312  */
    /* JADX WARN: Code duplicated, block: B:181:0x0324  */
    /* JADX WARN: Code duplicated, block: B:182:0x0327  */
    /* JADX WARN: Code duplicated, block: B:184:0x032a  */
    /* JADX WARN: Code duplicated, block: B:186:0x032f  */
    /* JADX WARN: Code duplicated, block: B:189:0x033b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x036b  */
    /* JADX WARN: Code duplicated, block: B:194:0x037f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0383  */
    /* JADX WARN: Code duplicated, block: B:198:0x0388  */
    /* JADX WARN: Code duplicated, block: B:201:0x0392  */
    /* JADX WARN: Code duplicated, block: B:202:0x0395  */
    /* JADX WARN: Code duplicated, block: B:206:0x03a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:212:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:213:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:215:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:217:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:220:0x03e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:223:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:226:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:227:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:231:0x0400 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0402  */
    /* JADX WARN: Code duplicated, block: B:234:0x0409  */
    /* JADX WARN: Code duplicated, block: B:237:0x0411  */
    /* JADX WARN: Code duplicated, block: B:238:0x0414  */
    /* JADX WARN: Code duplicated, block: B:242:0x041d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x041f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0424  */
    /* JADX WARN: Code duplicated, block: B:248:0x042e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0435  */
    /* JADX WARN: Code duplicated, block: B:253:0x043f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0441  */
    /* JADX WARN: Code duplicated, block: B:256:0x044a  */
    /* JADX WARN: Code duplicated, block: B:259:0x045c  */
    /* JADX WARN: Code duplicated, block: B:260:0x045f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0462  */
    /* JADX WARN: Code duplicated, block: B:263:0x0465  */
    /* JADX WARN: Code duplicated, block: B:264:0x0467  */
    /* JADX WARN: Code duplicated, block: B:267:0x0473 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x0475  */
    /* JADX WARN: Code duplicated, block: B:270:0x047a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0484  */
    /* JADX WARN: Code duplicated, block: B:274:0x0487  */
    /* JADX WARN: Code duplicated, block: B:278:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0492  */
    /* JADX WARN: Code duplicated, block: B:281:0x049b  */
    /* JADX WARN: Code duplicated, block: B:284:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:286:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:289:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:290:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:295:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:296:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:300:0x04d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:303:0x04de  */
    /* JADX WARN: Code duplicated, block: B:305:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x04f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:311:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:314:0x0557  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x0159  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01db  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:308:0x04f1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.food.databinding.l.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 4294967296L;
        }
        C();
    }
}
