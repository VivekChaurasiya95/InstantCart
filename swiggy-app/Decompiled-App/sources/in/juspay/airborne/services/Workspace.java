package in.juspay.airborne.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import androidx.annotation.Keep;
import com.facebook.appevents.c;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.airborne.utils.OTAUtils;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.oldapi.models.help.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 42\u00020\u0001:\u00014B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u000f\b\u0014\u0012\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0002\u0010\nJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000eH\u0002J\u001e\u0010!\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u000eJ\u001c\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0005J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050'J\u0010\u0010(\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0005J\u0018\u0010)\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020,2\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0005J\u0017\u0010.\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0003J!\u00101\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u00052\b\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00103R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lin/juspay/airborne/services/Workspace;", "", "ctx", "Landroid/content/Context;", "workspacePath", "", "fromAirborne", "", "(Landroid/content/Context;Ljava/lang/String;Z)V", "workspace", "(Lin/juspay/airborne/services/Workspace;)V", "assetManager", "Landroid/content/res/AssetManager;", "cacheRoot", "Ljava/io/File;", "getCacheRoot", "()Ljava/io/File;", "path", "getPath", "()Ljava/lang/String;", "root", "getRoot", "setRoot", "(Ljava/io/File;)V", "sharedPrefsList", "", "Landroid/content/SharedPreferences;", "clean", "", "copyAssetFile", LogCategory.CONTEXT, "assetPath", "destDir", "copyAssetsRecursively", "destRoot", "getFromSharedPreference", PayU3DS2Constants.KEY, "default", "getKeysInSharedPreference", "", "isInSharedPreference", b.OPEN, "filePath", "openAsset", "Ljava/io/InputStream;", "openInCache", "removeFromSharedPreference", "(Ljava/lang/String;)Lkotlin/Unit;", "setup", "writeToSharedPreference", "value", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;", "Companion", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public class Workspace {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FALLBACK_WORKSPACE = "juspay";

    @NotNull
    private static final String TAG = "Workspace";
    private static SharedPreferences fallbackSharedPreferencesGodel;
    private static SharedPreferences fallbackSharedPreferencesJuspay;

    @NotNull
    private final AssetManager assetManager;

    @NotNull
    private final File cacheRoot;
    private final boolean fromAirborne;

    @NotNull
    private final String path;

    @NotNull
    private File root;

    @NotNull
    private final List<SharedPreferences> sharedPrefsList;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lin/juspay/airborne/services/Workspace$Companion;", "", "()V", "FALLBACK_WORKSPACE", "", "TAG", "fallbackSharedPreferencesGodel", "Landroid/content/SharedPreferences;", "fallbackSharedPreferencesJuspay", "mkCacheRoot", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "workspacePath", "mkRoot", "trimFileSeparator", "path", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final File mkCacheRoot(Context ctx, String workspacePath) {
            File file = new File(ctx.getCacheDir(), workspacePath);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final File mkRoot(Context ctx, String workspacePath) {
            if (!StringsKt.K(workspacePath, RemoteSettings.FORWARD_SLASH_STRING, false)) {
                File dir = ctx.getDir(workspacePath, 0);
                dir.getClass();
                return dir;
            }
            int iQ = StringsKt.Q(workspacePath, IOUtils.DIR_SEPARATOR_UNIX, 0, 6);
            File file = new File(ctx.getDir(workspacePath.substring(0, iQ), 0), workspacePath.substring(iQ + 1));
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }

        @NotNull
        public final String trimFileSeparator(@NotNull String path) {
            path.getClass();
            return StringsKt.v0(path, SafeJsonPrimitive.NULL_CHAR, IOUtils.DIR_SEPARATOR_UNIX);
        }

        private Companion() {
        }
    }

    public Workspace(@NotNull Context context, @NotNull String str, boolean z) {
        context.getClass();
        str.getClass();
        Companion companion = INSTANCE;
        String strTrimFileSeparator = companion.trimFileSeparator(str);
        this.path = strTrimFileSeparator;
        this.fromAirborne = z;
        this.root = companion.mkRoot(context, strTrimFileSeparator);
        this.cacheRoot = companion.mkCacheRoot(context, strTrimFileSeparator);
        String strU = x.u(strTrimFileSeparator, IOUtils.DIR_SEPARATOR_UNIX, '_');
        AssetManager assets = context.getAssets();
        assets.getClass();
        this.assetManager = assets;
        ArrayList arrayList = new ArrayList();
        if (fallbackSharedPreferencesJuspay == null) {
            fallbackSharedPreferencesJuspay = context.getSharedPreferences(FALLBACK_WORKSPACE, 0);
        }
        if (fallbackSharedPreferencesGodel == null) {
            fallbackSharedPreferencesGodel = context.getSharedPreferences(PaymentConstants.Category.GODEL, 0);
        }
        if (strTrimFileSeparator.equals(FALLBACK_WORKSPACE)) {
            SharedPreferences sharedPreferences = fallbackSharedPreferencesJuspay;
            if (sharedPreferences != null) {
                arrayList.add(sharedPreferences);
            }
            SharedPreferences sharedPreferences2 = fallbackSharedPreferencesGodel;
            if (sharedPreferences2 != null) {
                arrayList.add(sharedPreferences2);
            }
        } else {
            arrayList.add(context.getSharedPreferences(strU, 0));
            SharedPreferences sharedPreferences3 = fallbackSharedPreferencesJuspay;
            if (sharedPreferences3 != null) {
                arrayList.add(sharedPreferences3);
            }
            SharedPreferences sharedPreferences4 = fallbackSharedPreferencesGodel;
            if (sharedPreferences4 != null) {
                arrayList.add(sharedPreferences4);
            }
        }
        this.sharedPrefsList = arrayList;
    }

    private final void copyAssetFile(Context context, String assetPath, File destDir) throws IOException {
        File file = new File(destDir, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, assetPath, assetPath));
        InputStream inputStreamOpen = context.getAssets().open(assetPath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                inputStreamOpen.getClass();
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.k(inputStreamOpen, fileOutputStream);
                fileOutputStream.close();
                inputStreamOpen.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.j(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                c.j(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    private final File open(File root, String filePath) {
        return new File(root, INSTANCE.trimFileSeparator(filePath));
    }

    public final void clean(@NotNull Context ctx) throws IOException {
        ctx.getClass();
        if (this.root.exists()) {
            OTAUtils.deleteRecursive(this.root);
            INSTANCE.mkRoot(ctx, this.path);
            setup(ctx);
        }
    }

    public final void copyAssetsRecursively(@NotNull Context context, @NotNull String assetPath, @NotNull File destRoot) throws IOException {
        context.getClass();
        assetPath.getClass();
        destRoot.getClass();
        String[] list = context.getAssets().list(assetPath);
        if (list == null) {
            return;
        }
        if (list.length == 0) {
            copyAssetFile(context, assetPath, destRoot);
            return;
        }
        File file = new File(destRoot, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, assetPath, assetPath));
        if (!file.exists()) {
            file.mkdirs();
        }
        for (String str : list) {
            if (assetPath.length() != 0) {
                str = assetPath + IOUtils.DIR_SEPARATOR_UNIX + str;
            }
            str.getClass();
            copyAssetsRecursively(context, str, file);
        }
    }

    @NotNull
    public final File getCacheRoot() {
        return this.cacheRoot;
    }

    public final String getFromSharedPreference(String key, String str) {
        Iterator<SharedPreferences> it = this.sharedPrefsList.iterator();
        while (it.hasNext()) {
            String string = it.next().getString(key, null);
            if (string != null) {
                return string;
            }
        }
        return str;
    }

    @NotNull
    public final Set<String> getKeysInSharedPreference() {
        HashSet hashSet = new HashSet();
        Iterator<SharedPreferences> it = this.sharedPrefsList.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().getAll().keySet());
        }
        return hashSet;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final File getRoot() {
        return this.root;
    }

    public final boolean isInSharedPreference(String key) {
        Iterator<SharedPreferences> it = this.sharedPrefsList.iterator();
        while (it.hasNext()) {
            if (it.next().contains(key)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final InputStream openAsset(@NotNull String filePath) throws IOException {
        InputStream inputStreamOpen;
        filePath.getClass();
        String strTrimFileSeparator = INSTANCE.trimFileSeparator(filePath);
        try {
            InputStream inputStreamOpen2 = this.assetManager.open(this.path + IOUtils.DIR_SEPARATOR_UNIX + strTrimFileSeparator);
            inputStreamOpen2.getClass();
            return inputStreamOpen2;
        } catch (IOException e2) {
            if (Intrinsics.e(this.path, FALLBACK_WORKSPACE)) {
                throw e2;
            }
            LogInstrumentation.d(TAG, e2 + ", trying fallback workspace.");
            boolean z = this.fromAirborne;
            AssetManager assetManager = this.assetManager;
            if (z) {
                inputStreamOpen = assetManager.open("airborne/" + strTrimFileSeparator);
            } else {
                inputStreamOpen = assetManager.open("juspay/" + strTrimFileSeparator);
            }
            inputStreamOpen.getClass();
            return inputStreamOpen;
        }
    }

    @NotNull
    public final File openInCache(@NotNull String filePath) {
        filePath.getClass();
        return open(this.cacheRoot, filePath);
    }

    public final Unit removeFromSharedPreference(String key) {
        SharedPreferences.Editor editorRemove;
        if (key == null) {
            return null;
        }
        Iterator<SharedPreferences> it = this.sharedPrefsList.iterator();
        while (it.hasNext()) {
            SharedPreferences.Editor editorEdit = it.next().edit();
            if (editorEdit != null && (editorRemove = editorEdit.remove(key)) != null) {
                editorRemove.apply();
            }
        }
        return Unit.f87273a;
    }

    public final void setRoot(@NotNull File file) {
        file.getClass();
        this.root = file;
    }

    public final void setup(@NotNull Context context) throws IOException {
        context.getClass();
        copyAssetsRecursively(context, this.path, this.root);
    }

    public final Unit writeToSharedPreference(String key, String value) {
        if (key == null) {
            return null;
        }
        this.sharedPrefsList.get(0).edit().putString(key, value).apply();
        return Unit.f87273a;
    }

    @NotNull
    public final File open(@NotNull String filePath) {
        filePath.getClass();
        return open(this.root, filePath);
    }

    public /* synthetic */ Workspace(Context context, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? false : z);
    }

    public Workspace(@NotNull Workspace workspace) {
        workspace.getClass();
        this.path = workspace.path;
        this.fromAirborne = workspace.fromAirborne;
        this.root = workspace.root;
        this.cacheRoot = workspace.cacheRoot;
        this.sharedPrefsList = workspace.sharedPrefsList;
        this.assetManager = workspace.assetManager;
    }
}
