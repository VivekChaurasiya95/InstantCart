package in.swiggy.android.tejas.network.utils;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    public static final j INSTANCE = new j();

    private j() {
    }

    public static boolean a(Exception exc) {
        if ((exc instanceof JsonSyntaxException) || (exc instanceof JsonIOException) || (exc instanceof MalformedJsonException) || (exc instanceof SerializationException)) {
            return true;
        }
        return ((exc instanceof IOException) && !(exc instanceof MalformedJsonException)) || (exc instanceof IllegalStateException) || (exc instanceof ProtoAdapter.EnumConstantNotFoundException);
    }

    public static void b(String str, Exception exc) {
        str.getClass();
        i.INSTANCE.getClass();
        String strD = i.d();
        if (a(exc)) {
            try {
                i.parseErrorReporter.invoke(str, exc, strD);
            } catch (Exception unused) {
            }
        }
    }
}
