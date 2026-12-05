package kotlinx.datetime;

import androidx.compose.runtime.z2;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.SignStyle;
import j$.time.temporal.ChronoField;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.format.a0;
import kotlinx.datetime.format.b0;
import kotlinx.datetime.format.c0;
import kotlinx.datetime.format.j0;
import kotlinx.datetime.format.k0;
import kotlinx.datetime.format.s0;
import kotlinx.datetime.format.t0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88427a;

    public /* synthetic */ v(int i2) {
        this.f88427a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f88427a) {
            case 0:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffsetId().toFormatter();
            case 1:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHmmss", "Z").toFormatter();
            case 2:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
            case 3:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
            case 4:
                kotlinx.datetime.format.t tVar = new kotlinx.datetime.format.t(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                kotlinx.datetime.format.j.c(tVar);
                com.bumptech.glide.f.i(tVar, '-');
                kotlinx.datetime.format.j.e(tVar);
                com.bumptech.glide.f.i(tVar, '-');
                kotlinx.datetime.format.h.d(tVar);
                return new kotlinx.datetime.format.u(tVar.build());
            case 5:
                kotlinx.datetime.format.t tVar2 = new kotlinx.datetime.format.t(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                kotlinx.datetime.format.j.c(tVar2);
                kotlinx.datetime.format.j.e(tVar2);
                kotlinx.datetime.format.h.d(tVar2);
                return new kotlinx.datetime.format.u(tVar2.build());
            case 6:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21);
                kotlinx.datetime.format.w wVar = new kotlinx.datetime.format.w(gVar);
                kotlinx.datetime.format.a aVar = (kotlinx.datetime.format.a) kotlinx.datetime.format.v.f88349a.getF87262a();
                aVar.getClass();
                if (aVar instanceof kotlinx.datetime.format.u) {
                    gVar.d(((kotlinx.datetime.format.u) aVar).f88347a);
                }
                com.bumptech.glide.f.e(wVar, new Function1[]{new io.ktor.client.b(16)}, new io.ktor.client.b(17));
                a0 a0Var = (a0) b0.f88304a.getF87262a();
                a0Var.getClass();
                gVar.d(a0Var.f88303a);
                return new kotlinx.datetime.format.x(wVar.build());
            case 7:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21);
                kotlinx.datetime.format.z zVar = new kotlinx.datetime.format.z(gVar2);
                Padding padding = Padding.ZERO;
                padding.getClass();
                gVar2.d(new kotlinx.datetime.internal.format.c(new kotlinx.datetime.format.n(padding)));
                com.bumptech.glide.f.i(zVar, ':');
                gVar2.d(new kotlinx.datetime.internal.format.c(new c0(padding)));
                com.bumptech.glide.f.e(zVar, new Function1[]{new io.ktor.client.b(18)}, new io.ktor.client.b(19));
                return new a0(zVar.build());
            case 8:
                j0 j0Var = new j0(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                com.bumptech.glide.f.e(j0Var, new Function1[]{new io.ktor.client.b(24)}, new io.ktor.client.b(25));
                return new k0(j0Var.build());
            case 9:
                j0 j0Var2 = new j0(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                com.bumptech.glide.f.e(j0Var2, new Function1[]{new io.ktor.client.b(26)}, new io.ktor.client.b(27));
                return new k0(j0Var2.build());
            case 10:
                j0 j0Var3 = new j0(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                j0.i(j0Var3);
                j0.j(j0Var3);
                return new k0(j0Var3.build());
            case 11:
                s0 s0Var = new s0(new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(21));
                kotlinx.datetime.format.j.c(s0Var);
                com.bumptech.glide.f.i(s0Var, '-');
                kotlinx.datetime.format.j.e(s0Var);
                return new t0(s0Var.build());
            case 12:
                return new kotlinx.serialization.f("kotlinx.datetime.DateTimeUnit.DateBased", kotlin.jvm.internal.q.a(c.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(e.class), kotlin.jvm.internal.q.a(g.class)}, new KSerializer[]{kotlinx.datetime.serializers.c.f88416a, kotlinx.datetime.serializers.h.f88421a});
            case 13:
                return new kotlinx.serialization.f("kotlinx.datetime.DateTimeUnit", kotlin.jvm.internal.q.a(j.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(e.class), kotlin.jvm.internal.q.a(g.class), kotlin.jvm.internal.q.a(i.class)}, new KSerializer[]{kotlinx.datetime.serializers.c.f88416a, kotlinx.datetime.serializers.h.f88421a, kotlinx.datetime.serializers.i.f88422a});
            case 14:
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
                if (StringsKt.T("kotlinx.datetime.DayBased")) {
                    com.google.gson.internal.c.t("Blank serial names are prohibited");
                    return null;
                }
                kotlinx.serialization.descriptors.a aVar2 = new kotlinx.serialization.descriptors.a("kotlinx.datetime.DayBased");
                EmptyList emptyList = EmptyList.f87280a;
                o0 o0Var = o0.f88561a;
                aVar2.a("days", o0.b, emptyList);
                return new kotlinx.serialization.descriptors.g("kotlinx.datetime.DayBased", kotlinx.serialization.descriptors.j.b, aVar2.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar2);
            case 15:
                SerialDescriptor[] serialDescriptorArr2 = new SerialDescriptor[0];
                if (StringsKt.T("kotlinx.datetime.MonthBased")) {
                    com.google.gson.internal.c.t("Blank serial names are prohibited");
                    return null;
                }
                kotlinx.serialization.descriptors.a aVar3 = new kotlinx.serialization.descriptors.a("kotlinx.datetime.MonthBased");
                EmptyList emptyList2 = EmptyList.f87280a;
                o0 o0Var2 = o0.f88561a;
                aVar3.a("months", o0.b, emptyList2);
                return new kotlinx.serialization.descriptors.g("kotlinx.datetime.MonthBased", kotlinx.serialization.descriptors.j.b, aVar3.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr2), aVar3);
            case 16:
                SerialDescriptor[] serialDescriptorArr3 = new SerialDescriptor[0];
                if (StringsKt.T("kotlinx.datetime.TimeBased")) {
                    com.google.gson.internal.c.t("Blank serial names are prohibited");
                    return null;
                }
                kotlinx.serialization.descriptors.a aVar4 = new kotlinx.serialization.descriptors.a("kotlinx.datetime.TimeBased");
                EmptyList emptyList3 = EmptyList.f87280a;
                v0 v0Var = v0.f88578a;
                aVar4.a("nanoseconds", v0.b, emptyList3);
                return new kotlinx.serialization.descriptors.g("kotlinx.datetime.TimeBased", kotlinx.serialization.descriptors.j.b, aVar4.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr3), aVar4);
            case 17:
                return (androidx.compose.ui.graphics.i) org.jetbrains.compose.resources.g.f90130a.getF87262a();
            case 18:
                return com.google.android.play.core.appupdate.b.F(1, 1, 0, 28);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new androidx.compose.ui.graphics.vector.e(1.0f, 1.0f, 1.0f, 1.0f, 0L, 0, false, 224).c();
            case 20:
                return new androidx.compose.ui.graphics.painter.a((androidx.compose.ui.graphics.i) org.jetbrains.compose.resources.g.f90130a.getF87262a());
            case 21:
                return (androidx.compose.ui.graphics.painter.c) org.jetbrains.compose.resources.g.f90131c.getF87262a();
            case 22:
                return (androidx.compose.ui.graphics.vector.f) org.jetbrains.compose.resources.g.b.getF87262a();
            case 23:
                return org.jetbrains.compose.resources.n.f90139a;
            case 24:
                z2 z2Var = org.jetbrains.compose.resources.p.f90141a;
                return org.jetbrains.compose.resources.b.f90126a;
            case 25:
                return 0L;
            case 26:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
