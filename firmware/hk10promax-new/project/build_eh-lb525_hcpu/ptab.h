#ifndef __PTAB__H__
#define __PTAB__H__




/* flash2 */
#undef  FLASH_TABLE_START_ADDR
#define FLASH_TABLE_START_ADDR                             (0x62000000)
#undef  FLASH_TABLE_SIZE
#define FLASH_TABLE_SIZE                                   (0x00020000)
#undef  FLASH_TABLE_OFFSET
#define FLASH_TABLE_OFFSET                                 (0x00000000)
#undef  FLASH_BOOT_PATCH_START_ADDR
#define FLASH_BOOT_PATCH_START_ADDR                        (0x62000000)
#undef  FLASH_BOOT_PATCH_SIZE
#define FLASH_BOOT_PATCH_SIZE                              (0x00010000)
#undef  FLASH_BOOT_PATCH_OFFSET
#define FLASH_BOOT_PATCH_OFFSET                            (0x00000000)
#undef  FLASH_CAL_TABLE_START_ADDR
#define FLASH_CAL_TABLE_START_ADDR                         (0x62005000)
#undef  FLASH_CAL_TABLE_SIZE
#define FLASH_CAL_TABLE_SIZE                               (0x00002000)
#undef  FLASH_CAL_TABLE_OFFSET
#define FLASH_CAL_TABLE_OFFSET                             (0x00005000)
#undef  HCPU_FLASH_CODE_START_ADDR
#define HCPU_FLASH_CODE_START_ADDR                         (0x622C0000)
#undef  HCPU_FLASH_CODE_SIZE
#define HCPU_FLASH_CODE_SIZE                               (0x003B9000)
#undef  HCPU_FLASH_CODE_OFFSET
#define HCPU_FLASH_CODE_OFFSET                             (0x002C0000)


/* psram1 */
#undef  HCPU_PSRAM_CODE_START_ADDR
#define HCPU_PSRAM_CODE_START_ADDR                         (0x60000000)
#undef  HCPU_PSRAM_CODE_SIZE
#define HCPU_PSRAM_CODE_SIZE                               (0x003B9000)
#undef  HCPU_PSRAM_CODE_OFFSET
#define HCPU_PSRAM_CODE_OFFSET                             (0x00000000)
#define CODE_START_ADDR                                    (HCPU_PSRAM_CODE_START_ADDR)
#define CODE_SIZE                                          (HCPU_PSRAM_CODE_SIZE)
#undef  PSRAM_DATA_START_ADDR
#define PSRAM_DATA_START_ADDR                              (0x603B9000)
#undef  PSRAM_DATA_SIZE
#define PSRAM_DATA_SIZE                                    (0x00C47000)
#undef  PSRAM_DATA_OFFSET
#define PSRAM_DATA_OFFSET                                  (0x003B9000)


/* psram1_cbus */
#undef  HCPU_PSRAM_CODE_START_ADDR
#define HCPU_PSRAM_CODE_START_ADDR                         (0x10000000)
#undef  HCPU_PSRAM_CODE_SIZE
#define HCPU_PSRAM_CODE_SIZE                               (0x003B9000)
#undef  HCPU_PSRAM_CODE_OFFSET
#define HCPU_PSRAM_CODE_OFFSET                             (0x00000000)
#define CODE_START_ADDR                                    (HCPU_PSRAM_CODE_START_ADDR)
#define CODE_SIZE                                          (HCPU_PSRAM_CODE_SIZE)


/* hpsys_ram */
#undef  RAM_BOOT_PATCH_START_ADDR
#define RAM_BOOT_PATCH_START_ADDR                          (0x20010000)
#undef  RAM_BOOT_PATCH_SIZE
#define RAM_BOOT_PATCH_SIZE                                (0x00010000)
#undef  RAM_BOOT_PATCH_OFFSET
#define RAM_BOOT_PATCH_OFFSET                              (0x00010000)
#undef  FLASH_BOOT_LOADER_START_ADDR
#define FLASH_BOOT_LOADER_START_ADDR                       (0x20020000)
#undef  FLASH_BOOT_LOADER_SIZE
#define FLASH_BOOT_LOADER_SIZE                             (0x00010000)
#undef  FLASH_BOOT_LOADER_OFFSET
#define FLASH_BOOT_LOADER_OFFSET                           (0x00020000)



#endif
