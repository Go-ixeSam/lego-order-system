import { Controller, Get } from '@nestjs/common';

@Controller('catalog')
export class CatalogController {
  @Get('sets')
  getSets() {
    return [{ set_num: '75192', name: 'Millennium Falcon', price: 899.99, stock: 12 }];
  }
}
