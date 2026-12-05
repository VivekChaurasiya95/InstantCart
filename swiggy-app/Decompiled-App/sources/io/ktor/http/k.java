package io.ktor.http;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Set;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f86199a = kotlin.collections.x.U(new Character[]{'(', ')', '<', '>', '@', ',', ';', ':', Character.valueOf(IOUtils.DIR_SEPARATOR_WINDOWS), '\"', Character.valueOf(IOUtils.DIR_SEPARATOR_UNIX), '[', ']', '?', '=', '{', '}', Character.valueOf(SafeJsonPrimitive.NULL_CHAR), '\t', '\n', '\r'});
}
