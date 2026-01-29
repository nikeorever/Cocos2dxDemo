package org.cocos2dx.javascript;

import org.cocos2dx.lib.Cocos2dxActivity;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge;

import java.util.Locale;

public final class LegoJsBridge {

    private LegoJsBridge() {}

    private static String escapeJsString(String s) {
        return s
                .replace("\\", "\\\\")
                .replace("'", "\\'")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }


    /**
     * Dispatch a native event to JS.
     */
    public static void emit(
            final int sessionId,
            final String eventName,
            final boolean terminal,
            final String payloadJson // nullable
    ) {
        String payload = payloadJson == null
                ? "null"
                : "'" + escapeJsString(payloadJson) + "'";

        final String js = buildJs(sessionId, eventName, terminal, payload);

        Cocos2dxHelper.runOnGLThread(new Runnable() {
            @Override
            public void run() {
                Cocos2dxJavascriptJavaBridge.evalString(js);
            }
        });
    }

    private static String buildJs(
            int sessionId,
            String eventName,
            boolean terminal,
            String payloadJson
    ) {
        String payload = payloadJson == null ? "null" : payloadJson;

        return String.format(Locale.ENGLISH,
                "Lego.__onNativeEvent(%d,{name:'%s',terminal:%s,payload:%s})",
                sessionId,
                eventName,
                terminal ? "true" : "false",
                payload
        );
    }
}

