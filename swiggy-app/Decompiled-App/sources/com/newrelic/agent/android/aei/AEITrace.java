package com.newrelic.agent.android.aei;

import com.newrelic.agent.android.logging.AgentLogManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes4.dex */
public class AEITrace {
    static final Pattern TRACE_HEADER_REGEXP = Pattern.compile(".*----- pid (?<pid>.\\d+) at (?<timeCreated>\\d{4}-\\d{2}-\\d{2}[T ]{0,}[0-9:.-]+) -----(?<body>.*$)");
    static final Pattern TRACE_THREADS_REGEXP = Pattern.compile(".*DALVIK THREADS \\((?<threadCnt>\\d+)\\):\\s(.*)----- end (\\d+) -----", 8);
    static final Pattern TRACE_THREAD_ID_REGEXP = Pattern.compile("^\"(?<threadName>.*)\" (.*)prio=(\\d+).*$");
    String createTime;
    String pid;
    final ArrayList<String> threads;

    public AEITrace() {
        this.threads = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$parseThreadsData$0(String str) {
        return !TRACE_THREAD_ID_REGEXP.matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$parseThreadsData$1(String str) {
        return !str.trim().matches("[(|-].*");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$parseThreadsData$2(String str) {
        return (String) Arrays.stream(str.split("\t")).filter(new d(1)).collect(Collectors.joining("\n"));
    }

    private ArrayList<String> parseThreadsData(String str) {
        if (str != null && !str.isEmpty()) {
            ArrayList<String> arrayList = this.threads;
            String[] strArrSplit = str.split("\t\t");
            ArrayList arrayList2 = new ArrayList(strArrSplit.length);
            int i2 = 0;
            for (String str2 : strArrSplit) {
                Objects.requireNonNull(str2);
                arrayList2.add(str2);
            }
            arrayList.addAll(Collections.unmodifiableList(arrayList2));
            this.threads.removeIf(new d(i2));
            this.threads.replaceAll(new e());
        }
        return this.threads;
    }

    public AEITrace decomposeFromSystemTrace(String str) {
        int length = str.length();
        int iCharCount = 0;
        int iCharCount2 = 0;
        while (iCharCount2 < length) {
            int iCodePointAt = str.codePointAt(iCharCount2);
            if (!Character.isWhitespace(iCodePointAt)) {
                break;
            }
            iCharCount2 += Character.charCount(iCodePointAt);
        }
        while (length > iCharCount2) {
            int iCodePointBefore = Character.codePointBefore(str, length);
            if (!Character.isWhitespace(iCodePointBefore)) {
                break;
            }
            length -= Character.charCount(iCodePointBefore);
        }
        String strReplace = str.substring(iCharCount2, length).replace('\n', '\t');
        Matcher matcher = TRACE_HEADER_REGEXP.matcher(strReplace);
        if (matcher.matches()) {
            String str2 = this.pid;
            if (str2 == null) {
                this.pid = matcher.group(1);
                break;
            }
            int length2 = str2.length();
            int iCharCount3 = 0;
            while (true) {
                if (iCharCount3 >= length2) {
                    this.pid = matcher.group(1);
                    break;
                }
                int iCodePointAt2 = str2.codePointAt(iCharCount3);
                if (!Character.isWhitespace(iCodePointAt2)) {
                    break;
                }
                iCharCount3 += Character.charCount(iCodePointAt2);
            }
            String strGroup = matcher.group(2);
            int length3 = strGroup.length();
            int iCharCount4 = 0;
            while (iCharCount4 < length3) {
                int iCodePointAt3 = strGroup.codePointAt(iCharCount4);
                if (!Character.isWhitespace(iCodePointAt3)) {
                    break;
                }
                iCharCount4 += Character.charCount(iCodePointAt3);
            }
            while (length3 > iCharCount4) {
                int iCodePointBefore2 = Character.codePointBefore(strGroup, length3);
                if (!Character.isWhitespace(iCodePointBefore2)) {
                    break;
                }
                length3 -= Character.charCount(iCodePointBefore2);
            }
            this.createTime = strGroup.substring(iCharCount4, length3);
        } else {
            AgentLogManager.getAgentLog().debug("The trace file does not contain the expected file header.");
        }
        Matcher matcher2 = TRACE_THREADS_REGEXP.matcher(strReplace);
        if (!matcher2.matches()) {
            AgentLogManager.getAgentLog().error("The trace file does not contain the expected threads data.");
            return this;
        }
        String strGroup2 = matcher2.group(2);
        int length4 = strGroup2.length();
        while (iCharCount < length4) {
            int iCodePointAt4 = strGroup2.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt4)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt4);
        }
        while (length4 > iCharCount) {
            int iCodePointBefore3 = Character.codePointBefore(strGroup2, length4);
            if (!Character.isWhitespace(iCodePointBefore3)) {
                break;
            }
            length4 -= Character.charCount(iCodePointBefore3);
        }
        parseThreadsData(strGroup2.substring(iCharCount, length4));
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getPid() {
        return this.pid;
    }

    public ArrayList<String> getThreads() {
        return this.threads;
    }

    public String toString() {
        return (String) this.threads.stream().collect(Collectors.joining("\n\n"));
    }

    public AEITrace(File file) {
        this();
    }

    public AEITrace(int i2, File file) {
        this(file);
        this.pid = String.valueOf(i2);
    }
}
