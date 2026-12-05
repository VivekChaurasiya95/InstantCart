package androidx.compose.foundation.text;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.gestures.Orientation;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.mlkit.genai.common.GenAiException;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5259a;

    public /* synthetic */ v0(int i2) {
        this.f5259a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5259a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                Orientation orientation = ((Boolean) obj2).booleanValue() ? Orientation.Vertical : Orientation.Horizontal;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new i2(orientation, ((Float) obj3).floatValue());
            case 3:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 4:
                return Unit.f87273a;
            case 5:
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj;
                long j2 = bVar.f6991a;
                return (9223372034707292159L & j2) != 9205357640488583168L ? new androidx.compose.animation.core.l(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & bVar.f6991a))) : androidx.compose.foundation.text.selection.f0.f5151a;
            case 7:
                androidx.compose.animation.core.l lVar = (androidx.compose.animation.core.l) obj;
                float f2 = lVar.f2590a;
                return new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(lVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32));
            case 8:
                return Unit.f87273a;
            case 9:
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8266m;
                kotlin.reflect.k kVar = androidx.compose.ui.semantics.y.f8268a[5];
                ((androidx.compose.ui.semantics.b0) obj).a(a0Var, Boolean.TRUE);
                return Unit.f87273a;
            case 10:
                ((androidx.compose.runtime.k1) obj).c();
                return Unit.f87273a;
            case 11:
                return obj;
            case 12:
                synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                    List list2 = androidx.compose.runtime.snapshots.m.f6755i;
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((Function1) list2.get(i2)).invoke(obj);
                    }
                }
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                obj.getClass();
                List list3 = (List) obj;
                Object obj4 = list3.get(0);
                androidx.work.impl.model.e eVar = androidx.compose.ui.text.q0.f8614a;
                Boolean bool = Boolean.FALSE;
                androidx.compose.ui.text.h hVar = (Intrinsics.e(obj4, bool) || obj4 == null) ? null : (androidx.compose.ui.text.h) ((Function1) eVar.f12623c).invoke(obj4);
                hVar.getClass();
                Object obj5 = list3.get(1);
                int i3 = androidx.compose.ui.text.a1.f8308c;
                androidx.compose.ui.text.a1 a1Var = (Intrinsics.e(obj5, bool) || obj5 == null) ? null : (androidx.compose.ui.text.a1) ((Function1) androidx.compose.ui.text.q0.p.f12623c).invoke(obj5);
                a1Var.getClass();
                return new androidx.compose.ui.text.input.y(hVar, a1Var.f8309a, (androidx.compose.ui.text.a1) null);
            case 15:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 16:
                Context context2 = (Context) obj;
                context2.getClass();
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            case 17:
                ((CreationExtras) obj).getClass();
                return new androidx.navigation.r();
            case 18:
                ((CreationExtras) obj).getClass();
                return new androidx.navigation.fragment.g.a();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.sqlite.c cVar = (androidx.sqlite.c) obj;
                cVar.getClass();
                return Boolean.valueOf(cVar.s1());
            case 20:
                androidx.sqlite.c cVar2 = (androidx.sqlite.c) obj;
                cVar2.getClass();
                SetBuilder setBuilder = new SetBuilder();
                while (cVar2.s1()) {
                    setBuilder.add(Integer.valueOf((int) cVar2.getLong(0)));
                }
                return kotlin.collections.x0.a(setBuilder);
            case 21:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.b = false;
                return Unit.f87273a;
            case 22:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88614a = true;
                gVar2.b = false;
                gVar2.f88616d = true;
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 23:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                gVar3.getClass();
                gVar3.f88614a = true;
                gVar3.b = true;
                return Unit.f87273a;
            case 24:
                kotlinx.serialization.json.g gVar4 = (kotlinx.serialization.json.g) obj;
                gVar4.getClass();
                gVar4.f88615c = true;
                return Unit.f87273a;
            case 25:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 26:
                kotlinx.serialization.json.g gVar5 = (kotlinx.serialization.json.g) obj;
                gVar5.getClass();
                gVar5.f88616d = true;
                gVar5.b = false;
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                kotlinx.serialization.json.g gVar6 = (kotlinx.serialization.json.g) obj;
                gVar6.getClass();
                gVar6.f88616d = true;
                gVar6.b = false;
                gVar6.f88615c = true;
                return Unit.f87273a;
            case 28:
                kotlinx.serialization.json.g gVar7 = (kotlinx.serialization.json.g) obj;
                gVar7.getClass();
                gVar7.f88616d = true;
                gVar7.b = false;
                gVar7.f88615c = true;
                return Unit.f87273a;
            default:
                kotlinx.serialization.json.g gVar8 = (kotlinx.serialization.json.g) obj;
                gVar8.getClass();
                gVar8.f88615c = true;
                return Unit.f87273a;
        }
    }
}
