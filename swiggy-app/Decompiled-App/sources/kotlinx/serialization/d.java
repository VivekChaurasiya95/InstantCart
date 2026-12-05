package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends kotlinx.serialization.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.c f88464a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f88465c;

    public d(kotlin.reflect.c cVar) {
        cVar.getClass();
        this.f88464a = cVar;
        this.b = EmptyList.f87280a;
        this.f88465c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.widget_item_textbanner.c(this, 28));
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlin.reflect.c c() {
        return this.f88464a;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f88465c.getF87262a();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f88464a + ')';
    }

    public d(kotlin.jvm.internal.f fVar, Annotation[] annotationArr) {
        this(fVar);
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
