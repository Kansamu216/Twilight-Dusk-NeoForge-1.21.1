package github.gold_block.util;

import github.gold_block.TwilightDusk;

/**
 * 事件处理安全包装。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code util/EventGuard}：捕获事件处理器抛出的任何异常，
 * 记录后继续执行，避免单个可恢复错误打断整条事件链。</p>
 */
public final class EventGuard {
    private EventGuard() {
    }

    public static void run(Runnable handler) {
        try {
            handler.run();
        } catch (Throwable throwable) {
            TwilightDusk.LOGGER.error("Twilight Dusk event handler failed", throwable);
        }
    }
}
