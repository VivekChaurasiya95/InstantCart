package kotlinx.serialization.descriptors;

import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public interface SerialDescriptor {
    default boolean b() {
        return false;
    }

    int c(String str);

    com.facebook.appevents.internal.e d();

    int e();

    String f(int i2);

    List g(int i2);

    default List getAnnotations() {
        return EmptyList.f87280a;
    }

    SerialDescriptor h(int i2);

    String i();

    default boolean isInline() {
        return false;
    }

    boolean j(int i2);
}
