package androidx.savedstate.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import androidx.savedstate.serialization.serializers.n;
import androidx.savedstate.serialization.serializers.o;
import com.facebook.appevents.j;
import java.io.Serializable;
import kotlin.jvm.internal.q;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SerialDescriptor f11948a = new kotlinx.serialization.d(q.a(CharSequence.class)).getDescriptor();
    public static final SerialDescriptor b = new kotlinx.serialization.d(q.a(Parcelable.class)).getDescriptor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SerialDescriptor f11949c = new kotlinx.serialization.d(q.a(Serializable.class)).getDescriptor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SerialDescriptor f11950d = new kotlinx.serialization.d(q.a(IBinder.class)).getDescriptor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlinx.serialization.internal.c f11951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlinx.serialization.internal.c f11952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlinx.serialization.internal.d f11953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final kotlinx.serialization.internal.d f11954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final kotlinx.serialization.internal.c f11955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final kotlinx.serialization.internal.c f11956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final kotlinx.serialization.internal.d f11957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final kotlinx.serialization.internal.d f11958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SerialDescriptor f11959m;
    public static final SerialDescriptor n;
    public static final SerialDescriptor o;

    static {
        androidx.savedstate.serialization.serializers.e eVar = androidx.savedstate.serialization.serializers.e.b;
        q.a(Parcelable.class);
        eVar.getClass();
        SerialDescriptor descriptor = eVar.getDescriptor();
        descriptor.getClass();
        f11951e = new kotlinx.serialization.internal.c(descriptor, 0);
        kotlinx.serialization.d dVar = new kotlinx.serialization.d(q.a(Parcelable.class));
        q.a(Parcelable.class);
        SerialDescriptor descriptor2 = dVar.getDescriptor();
        descriptor2.getClass();
        f11952f = new kotlinx.serialization.internal.c(descriptor2, 0);
        SerialDescriptor descriptor3 = eVar.getDescriptor();
        descriptor3.getClass();
        f11953g = new kotlinx.serialization.internal.d(descriptor3, 0);
        SerialDescriptor descriptor4 = new kotlinx.serialization.d(q.a(Parcelable.class)).getDescriptor();
        descriptor4.getClass();
        f11954h = new kotlinx.serialization.internal.d(descriptor4, 0);
        androidx.savedstate.serialization.serializers.c cVar = androidx.savedstate.serialization.serializers.c.f11972a;
        q.a(CharSequence.class);
        SerialDescriptor descriptor5 = cVar.getDescriptor();
        descriptor5.getClass();
        f11955i = new kotlinx.serialization.internal.c(descriptor5, 0);
        kotlinx.serialization.d dVar2 = new kotlinx.serialization.d(q.a(CharSequence.class));
        q.a(CharSequence.class);
        SerialDescriptor descriptor6 = dVar2.getDescriptor();
        descriptor6.getClass();
        f11956j = new kotlinx.serialization.internal.c(descriptor6, 0);
        kotlinx.serialization.descriptors.g gVar = androidx.savedstate.serialization.serializers.c.b;
        gVar.getClass();
        f11957k = new kotlinx.serialization.internal.d(gVar, 0);
        SerialDescriptor descriptor7 = new kotlinx.serialization.d(q.a(CharSequence.class)).getDescriptor();
        descriptor7.getClass();
        f11958l = new kotlinx.serialization.internal.d(descriptor7, 0);
        n nVar = o.Companion;
        f11959m = nVar.serializer(eVar).getDescriptor();
        n = nVar.serializer(new kotlinx.serialization.d(q.a(Parcelable.class))).getDescriptor();
        o = nVar.serializer(j.x(new kotlinx.serialization.d(q.a(Parcelable.class)))).getDescriptor();
    }
}
