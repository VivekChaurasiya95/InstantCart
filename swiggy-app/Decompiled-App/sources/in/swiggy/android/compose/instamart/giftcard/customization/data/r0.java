package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f33230a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r0 r0Var = new r0();
        f33230a = r0Var;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.ThemeSelectorDto", r0Var, 6);
        l1Var.k("header", true);
        l1Var.k("theme_ids", true);
        l1Var.l(new d(new String[]{"themeIds"}));
        l1Var.k("default_selected_theme_id", true);
        l1Var.l(new d(new String[]{"defaultSelectedThemeId"}));
        l1Var.k("item_style", true);
        l1Var.l(new d(new String[]{"itemStyle"}));
        l1Var.k("corner_radius", true);
        l1Var.l(new d(new String[]{"cornerRadius"}));
        l1Var.k("themes", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = t0.f33233g;
        return new KSerializer[]{com.facebook.appevents.j.x(t.f33232a), lazyArr[1].getF87262a(), com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x(w.f33240a), com.facebook.appevents.j.x(a.f33193a), lazyArr[5].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = t0.f33233g;
        boolean z = true;
        int i2 = 0;
        v vVar = null;
        List list = null;
        String str = null;
        y yVar = null;
        c cVar = null;
        List list2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    vVar = (v) aVarB.n(serialDescriptor, 0, t.f33232a, vVar);
                    i2 |= 1;
                    break;
                case 1:
                    list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                    i2 |= 2;
                    break;
                case 2:
                    str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                    i2 |= 4;
                    break;
                case 3:
                    yVar = (y) aVarB.n(serialDescriptor, 3, w.f33240a, yVar);
                    i2 |= 8;
                    break;
                case 4:
                    cVar = (c) aVarB.n(serialDescriptor, 4, a.f33193a, cVar);
                    i2 |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.x(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), list2);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new t0(i2, vVar, list, str, yVar, cVar, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t0 t0Var = (t0) obj;
        t0Var.getClass();
        List list = t0Var.f33238f;
        c cVar = t0Var.f33237e;
        y yVar = t0Var.f33236d;
        String str = t0Var.f33235c;
        List list2 = t0Var.b;
        v vVar = t0Var.f33234a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = t0.f33233g;
        if (bVarB.o(serialDescriptor) || vVar != null) {
            bVarB.i(serialDescriptor, 0, t.f33232a, vVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list2, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || yVar != null) {
            bVarB.i(serialDescriptor, 3, w.f33240a, yVar);
        }
        if (bVarB.o(serialDescriptor) || cVar != null) {
            bVarB.i(serialDescriptor, 4, a.f33193a, cVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }
}
