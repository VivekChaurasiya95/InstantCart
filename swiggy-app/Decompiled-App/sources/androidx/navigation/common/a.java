package androidx.navigation.common;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static int NavAction_android_id = 0;
    public static int NavAction_destination = 1;
    public static int NavAction_enterAnim = 2;
    public static int NavAction_exitAnim = 3;
    public static int NavAction_launchSingleTop = 4;
    public static int NavAction_popEnterAnim = 5;
    public static int NavAction_popExitAnim = 6;
    public static int NavAction_popUpTo = 7;
    public static int NavAction_popUpToInclusive = 8;
    public static int NavAction_popUpToSaveState = 9;
    public static int NavAction_restoreState = 10;
    public static int NavArgument_android_defaultValue = 1;
    public static int NavArgument_android_name = 0;
    public static int NavArgument_argType = 2;
    public static int NavArgument_nullable = 3;
    public static int NavDeepLink_action = 1;
    public static int NavDeepLink_android_autoVerify = 0;
    public static int NavDeepLink_mimeType = 2;
    public static int NavDeepLink_uri = 3;
    public static int NavGraphNavigator_startDestination = 0;
    public static int Navigator_android_id = 1;
    public static int Navigator_android_label = 0;
    public static int Navigator_route = 2;
    public static int[] NavAction = {R.attr.id, in.swiggy.android.R.attr.destination, in.swiggy.android.R.attr.enterAnim, in.swiggy.android.R.attr.exitAnim, in.swiggy.android.R.attr.launchSingleTop, in.swiggy.android.R.attr.popEnterAnim, in.swiggy.android.R.attr.popExitAnim, in.swiggy.android.R.attr.popUpTo, in.swiggy.android.R.attr.popUpToInclusive, in.swiggy.android.R.attr.popUpToSaveState, in.swiggy.android.R.attr.restoreState};
    public static int[] NavArgument = {R.attr.name, R.attr.defaultValue, in.swiggy.android.R.attr.argType, in.swiggy.android.R.attr.nullable};
    public static int[] NavDeepLink = {R.attr.autoVerify, in.swiggy.android.R.attr.action, in.swiggy.android.R.attr.mimeType, in.swiggy.android.R.attr.uri};
    public static int[] NavGraphNavigator = {in.swiggy.android.R.attr.startDestination};
    public static int[] Navigator = {R.attr.label, R.attr.id, in.swiggy.android.R.attr.route};
}
