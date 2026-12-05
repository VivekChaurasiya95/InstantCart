package in.swiggy.android.imPdp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.instamart_base.product.BadgeType;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends z {
    public static final androidx.work.impl.model.z H;
    public final w A;
    public in.swiggy.android.instamart.pdp.a B;
    public boolean C;
    public final FrameLayout D;
    public final FrameLayout E;
    public final FrameLayout F;
    public long G;
    public final r w;
    public final s x;
    public final t y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"layout_source_card"}, new int[]{7}, new int[]{in.swiggy.android.imPdp.n.layout_source_card});
        zVar.Q(1, new String[]{"layout_inst_upgrade"}, new int[]{5}, new int[]{in.swiggy.android.imPdp.n.layout_inst_upgrade});
        zVar.Q(2, new String[]{"layout_handpicked_card"}, new int[]{6}, new int[]{in.swiggy.android.imPdp.n.layout_handpicked_card});
        zVar.Q(3, new String[]{"layout_gourmet"}, new int[]{8}, new int[]{in.swiggy.android.imPdp.n.layout_gourmet});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, H, null);
        r rVar = (r) objArrX[8];
        s sVar = (s) objArrX[6];
        t tVar = (t) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        w wVar = (w) objArrX[7];
        this.w = rVar;
        this.x = sVar;
        this.y = tVar;
        this.z = appCompatImageView;
        this.A = wVar;
        this.G = -1L;
        if (rVar != null) {
            rVar.f10148k = this;
        }
        if (sVar != null) {
            sVar.f10148k = this;
        }
        if (tVar != null) {
            tVar.f10148k = this;
        }
        appCompatImageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        this.D = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[2];
        this.E = frameLayout2;
        frameLayout2.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrX[3];
        this.F = frameLayout3;
        frameLayout3.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (98 == i2) {
            this.C = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.G |= 16;
            }
            c(98);
            C();
            return true;
        }
        if (104 == i2) {
            a0(((Boolean) obj).booleanValue());
            return true;
        }
        if (18 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamart.pdp.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart.pdp.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.G |= 64;
        }
        c(18);
        C();
    }

    public final void a0(boolean z) {
        synchronized (this) {
            this.G |= 32;
        }
        c(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        C();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        String str2;
        int i6;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        boolean z2 = this.C;
        in.swiggy.android.instamart.pdp.a aVar = this.B;
        long j5 = j2 & 192;
        String str3 = null;
        BadgeType badgeType = null;
        int i7 = 0;
        if (j5 != 0) {
            if (aVar != null) {
                String str4 = aVar.f54024c;
                BadgeType badgeType2 = aVar.f54023a;
                z = aVar.f54027f;
                i6 = aVar.f54029h;
                str2 = aVar.b;
                i4 = aVar.f54028g;
                str = str4;
                badgeType = badgeType2;
            } else {
                str = null;
                str2 = null;
                i4 = 0;
                z = false;
                i6 = 0;
            }
            j3 = 0;
            boolean z3 = badgeType == BadgeType.BADGE_TYPE_GOURMET;
            boolean z4 = badgeType == BadgeType.BADGE_TYPE_INSTA_UPGRADE;
            j4 = 192;
            boolean z5 = badgeType == BadgeType.BADGE_TYPE_HANDPICKED;
            if (j5 != 0) {
                j2 |= z3 ? 8192L : 4096L;
            }
            if ((j2 & 192) != 0) {
                j2 |= z4 ? 2048L : FileUtils.ONE_KB;
            }
            if ((j2 & 192) != 0) {
                j2 |= z5 ? 512L : 256L;
            }
            int i8 = z3 ? 0 : 8;
            i3 = z4 ? 0 : 8;
            i5 = i8;
            i2 = z5 ? 0 : 8;
            i7 = i6;
            str3 = str2;
        } else {
            j3 = 0;
            j4 = 192;
            str = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z = false;
        }
        if ((j2 & j4) != j3) {
            this.w.Z(str3);
            this.x.Z(str3);
            this.y.c0(str3);
            this.y.Z(i7);
            this.y.a0(i4);
            com.facebook.appevents.c.z0(this.z, z);
            com.google.android.play.core.splitinstall.l.K(this.z, str, BucketKey$BucketKeyValue.MODERATE_HIGH);
            kotlin.jvm.internal.m.d(this.D, i3);
            kotlin.jvm.internal.m.d(this.E, i2);
            kotlin.jvm.internal.m.d(this.F, i5);
            this.A.a0(str3);
            this.A.Z(i7);
        }
        if ((160 & j2) != j3) {
            this.y.getClass();
        }
        if ((j2 & 144) != j3) {
            com.facebook.appevents.c.z0(this.A.f10142e, z2);
        }
        this.y.h();
        this.x.h();
        this.A.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.y.p() || this.x.p() || this.A.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 128L;
        }
        this.y.t();
        this.x.t();
        this.A.t();
        this.w.t();
        C();
    }
}
