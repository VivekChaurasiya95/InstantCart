package androidx.savedstate.serialization;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.camera.camera2.internal.l;
import androidx.savedstate.serialization.serializers.i;
import androidx.savedstate.serialization.serializers.p;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.android.gms.common.api.internal.e0;
import defpackage.w;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.h;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.google.android.gms.dynamite.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f11967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f11968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f11969m;

    public g(Bundle bundle, d dVar) {
        dVar.getClass();
        this.f11967k = bundle;
        this.f11968l = dVar;
        this.f11969m = "";
    }

    public static void M0(d dVar, SerialDescriptor serialDescriptor, Bundle bundle) {
        if (dVar.b == 1 && !bundle.containsKey("type")) {
            if (Intrinsics.e(serialDescriptor.d(), j.b) || Intrinsics.e(serialDescriptor.d(), j.f88495e)) {
                String strI = serialDescriptor.i();
                strI.getClass();
                bundle.putString("type", strI);
            }
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void B(int i2) {
        x.t0(this.f11969m, i2, this.f11967k);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void G(String str) {
        str.getClass();
        String str2 = this.f11969m;
        str2.getClass();
        this.f11967k.putString(str2, str);
    }

    @Override // com.google.android.gms.dynamite.f
    public final void V(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        this.f11969m = serialDescriptor.f(i2);
        if (this.f11968l.b == 1) {
            Bundle bundle = this.f11967k;
            boolean zContainsKey = bundle.containsKey("type");
            boolean zE = Intrinsics.e(this.f11969m, "type");
            if (zContainsKey && zE) {
                com.google.gson.internal.c.t(l.v(w.v("SavedStateEncoder for ", com.google.android.play.core.appupdate.b.m0(bundle, "type"), " has property '"), this.f11969m, "' that conflicts with the class discriminator. You can rename a property with @SerialName annotation."));
            }
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final e0 a() {
        return this.f11968l.f11961a;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final kotlinx.serialization.encoding.b b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zE = Intrinsics.e(this.f11969m, "");
        Bundle bundle = this.f11967k;
        d dVar = this.f11968l;
        if (zE) {
            M0(dVar, serialDescriptor, bundle);
            return this;
        }
        p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        x.v0(bundle, this.f11969m, bundleG);
        M0(dVar, serialDescriptor, bundleG);
        return new g(bundleG, dVar);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(h hVar, Object obj) {
        hVar.getClass();
        SerialDescriptor descriptor = hVar.getDescriptor();
        if (Intrinsics.e(descriptor, c.f11948a)) {
            androidx.savedstate.serialization.serializers.c cVar = androidx.savedstate.serialization.serializers.c.f11972a;
            obj.getClass();
            androidx.savedstate.serialization.serializers.c.b(this, (CharSequence) obj);
            return;
        }
        if (Intrinsics.e(descriptor, c.b)) {
            androidx.savedstate.serialization.serializers.e eVar = androidx.savedstate.serialization.serializers.e.b;
            obj.getClass();
            eVar.serialize(this, (Parcelable) obj);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11949c)) {
            androidx.savedstate.serialization.serializers.d dVar = androidx.savedstate.serialization.serializers.d.b;
            obj.getClass();
            dVar.serialize(this, (Serializable) obj);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11950d)) {
            kotlinx.serialization.descriptors.g gVar = androidx.savedstate.serialization.serializers.f.f11975a;
            obj.getClass();
            IBinder iBinder = (IBinder) obj;
            iBinder.getClass();
            if (!(this instanceof g)) {
                kotlinx.io.a.q(y.s(androidx.savedstate.serialization.serializers.f.f11975a.f88482a, this));
                return;
            }
            String str = this.f11969m;
            str.getClass();
            this.f11967k.putBinder(str, iBinder);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11955i) || Intrinsics.e(descriptor, c.f11956j)) {
            kotlinx.serialization.descriptors.g gVar2 = androidx.savedstate.serialization.serializers.a.f11970a;
            obj.getClass();
            CharSequence[] charSequenceArr = (CharSequence[]) obj;
            charSequenceArr.getClass();
            if (!(this instanceof g)) {
                kotlinx.io.a.q(y.s(androidx.savedstate.serialization.serializers.a.f11970a.f88482a, this));
                return;
            }
            String str2 = this.f11969m;
            str2.getClass();
            this.f11967k.putCharSequenceArray(str2, charSequenceArr);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11957k) || Intrinsics.e(descriptor, c.f11958l)) {
            androidx.savedstate.serialization.serializers.b bVar = androidx.savedstate.serialization.serializers.b.f11971a;
            obj.getClass();
            bVar.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11951e) || Intrinsics.e(descriptor, c.f11952f)) {
            kotlinx.serialization.descriptors.g gVar3 = androidx.savedstate.serialization.serializers.h.f11978a;
            obj.getClass();
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            parcelableArr.getClass();
            if (!(this instanceof g)) {
                kotlinx.io.a.q(y.s(androidx.savedstate.serialization.serializers.h.f11978a.f88482a, this));
                return;
            }
            String str3 = this.f11969m;
            str3.getClass();
            this.f11967k.putParcelableArray(str3, parcelableArr);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11953g) || Intrinsics.e(descriptor, c.f11954h)) {
            i iVar = i.f11979a;
            obj.getClass();
            iVar.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.e(descriptor, c.f11959m) || Intrinsics.e(descriptor, c.n) || Intrinsics.e(descriptor, c.o)) {
            p pVar = p.f11987a;
            obj.getClass();
            pVar.serialize(this, (SparseArray) obj);
            return;
        }
        SerialDescriptor descriptor2 = hVar.getDescriptor();
        boolean zE = Intrinsics.e(descriptor2, b.f11940a);
        Bundle bundle = this.f11967k;
        if (zE) {
            String str4 = this.f11969m;
            obj.getClass();
            str4.getClass();
            bundle.putIntegerArrayList(str4, com.facebook.appevents.ml.g.S((List) obj));
            return;
        }
        if (Intrinsics.e(descriptor2, b.b)) {
            String str5 = this.f11969m;
            obj.getClass();
            x.w0(bundle, str5, (List) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11941c)) {
            String str6 = this.f11969m;
            obj.getClass();
            str6.getClass();
            bundle.putBooleanArray(str6, (boolean[]) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11942d)) {
            String str7 = this.f11969m;
            obj.getClass();
            str7.getClass();
            bundle.putCharArray(str7, (char[]) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11943e)) {
            String str8 = this.f11969m;
            obj.getClass();
            str8.getClass();
            bundle.putDoubleArray(str8, (double[]) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11944f)) {
            String str9 = this.f11969m;
            obj.getClass();
            str9.getClass();
            bundle.putFloatArray(str9, (float[]) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11945g)) {
            String str10 = this.f11969m;
            obj.getClass();
            str10.getClass();
            bundle.putIntArray(str10, (int[]) obj);
            return;
        }
        if (Intrinsics.e(descriptor2, b.f11946h)) {
            String str11 = this.f11969m;
            obj.getClass();
            str11.getClass();
            bundle.putLongArray(str11, (long[]) obj);
            return;
        }
        if (!Intrinsics.e(descriptor2, b.f11947i)) {
            hVar.serialize(this, obj);
            return;
        }
        String str12 = this.f11969m;
        obj.getClass();
        str12.getClass();
        bundle.putStringArray(str12, (String[]) obj);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void f(double d2) {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putDouble(str, d2);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void h(byte b) {
        x.t0(this.f11969m, b, this.f11967k);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void l(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        x.t0(this.f11969m, i2, this.f11967k);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void n(long j2) {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putLong(str, j2);
    }

    @Override // kotlinx.serialization.encoding.b
    public final boolean o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.f11968l.getClass();
        return false;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void p() {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putString(str, null);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void q(short s) {
        x.t0(this.f11969m, s, this.f11967k);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void s(boolean z) {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putBoolean(str, z);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void v(float f2) {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putFloat(str, f2);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void w(char c2) {
        String str = this.f11969m;
        str.getClass();
        this.f11967k.putChar(str, c2);
    }
}
